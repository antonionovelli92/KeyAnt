#!/usr/bin/env python3
"""Recreate a clean KeyAnt 0.7.52 source tree without signing material or a build cache."""
import argparse
import hashlib
from pathlib import Path
import subprocess
import zipfile

BASE = "b8c9ddcb844141a836dd0ba873380a198fa4bb914430ac384868139b0623c57c"
TREES = {
    "0.7.52": "d1ed1a8230c9752c20c7447d429c0a23cd92d4e2",
    "0.7.51": "07deb42fc1875105fd6ba23932fdc546660e3952",
    "0.7.50": "795e8dc637cdc66df12b4103b7d724a354918f8f",
    "0.7.49": "302f7ba36a9ab9b7768497b2c961361860760397",
    "0.7.48": "9a296b70144f87a3150eea68ec9ad8b584084664",
    "0.7.47": "1617ca3ab23443b93d37f2f4566fb2c48cb2f55f",
    "0.7.46": "72c275bdbe9788877ee309905c34843c6f1c1c3e",
    "0.7.45": "377f66a88515ce2b65a8bf8b307c3401f28372da",
    "0.7.44": "5d947936075309ffa8e08557cd9370835fc84c76",
    "0.7.43": "f1a3100f8ecbb83a899e254ee56300987663ffb7",
    "0.7.42": "6c9de4450cbd6bf734abaa4dc8a84d1b926d78da",
    "0.7.41": "c967ec75d35251e1a1c4b13a1ee9bbdd2a60b381",
    "0.7.40": "d5c157f395874585d171b0619c6a80de38eadcfc",
    "0.7.39": "54d1401e7775c9a1830dfc5f0055aeb97c4e2a80",
    "0.7.38": "544b4e23c15786db367432f4674bc036da989b1f",
    "0.7.37": "aa70c155ccbafa7170aca65c07bce63805129cf7",
    "0.7.36": "932dc8436720a787d655974728e6f102e90dbcf1",
    "0.7.35": "432b6f61df67dce79105e66a24f74796060d5b3c",
    "0.7.34": "ca64f3a7c047f5117d06d9c5105a42b97a7575e3",
    "0.7.33": "4bae4660510451ed4dce433f1c505696c5922eff",
    "0.7.32": "196e070ad8e65f3ec983584dbd04f04052e9d0e8",
    "0.7.31": "d51cda86212b20827d1659e58062d2b8d58e5060",
    "0.7.30": "9d6aac11d37a0cc4853c2a3f95fcaa23b666d8cf",
    "0.7.29": "d96147d36264265141215c79185d9e1fc4fc4190",
    "0.7.28": "26627c5eff9c1f44dc355c36e86b5b245e8ac62e",
    "0.7.27": "7d2584a988d1b04175689a64a20364340f845618",
    "0.7.26": "9b787377c80d571fc05df87cde71bbfc12fc200c",
    "0.7.25": "c37ad9547790ba4921fe12c8a9aa8aa727e67757",
    "0.7.24": "ada3136d55ade1060e99017e6104874171d2edf9",
    "0.7.23": "62482c8dee316f028a59ccae79fc533481a11ecb",
    "0.7.22": "103fb366a3bdbe2531f15e7d62bbe0383e88bd20",
    "0.7.21": "f5dcd5da3ba95a063834d20f85097c78b8a05010",
    "0.7.20": "e381bd8a481e6d1c9d4923cd7d0c027d84c2a60a",
    "0.7.19": "1af2f06c85490399758577826f77e8b99c9014d1",
    "0.7.18": "c67da2a75889b728f79e0d0a55f52f1e50531b44",
    "0.7.17": "450e82744e106f000e9a2fc66d01e7e08aad8d37",
    "0.7.16": "8ef5fc348067a94b9a1340a3332c62a464a8fb19",
    "0.7.15": "df8ceecb4a6327a46b6ff0d9b5dd7dd12c8dd3c4",
    "0.7.14": "672775f8264969525227197b66a4d4d50ab1ed63",
    "0.7.13": "6bf8d3c80165d566c3e161f01d57efa5c79cc2ce",
    "0.7.12": "20f86174a0893218826166db4341d7a46545d724",
    "0.7.11": "9c3b04253d0d9d46cd6872214860dc6348c84d9f",
    "0.7.10": "21a3b9e2ff8a1c182acdcae44c1e58f8b9f16858",
    "0.7.9": "1e546028b092de654c9d2b31d97d638c6eb2239b",
    "0.7.7": "611acfcb69e52da20f80a80f50c094c2d86fb4ce",
    "0.7.8": "ca2f45c8a7482ab63fa7e3e913fdf1050e2bf8f2",
}
VERSIONS = ["0.6.97", "0.6.98", "0.6.99"] + [f"0.7.{i}" for i in range(53)]
PATCHES = Path(__file__).resolve().parents[1] / "patches"


def restore(archive, target):
    if hashlib.sha256(archive.read_bytes()).hexdigest() != BASE:
        raise ValueError("Expected the original KeyAnt-0.6.97-sorgenti.zip release asset")
    target.mkdir(parents=True, exist_ok=False)
    with zipfile.ZipFile(archive) as source:
        source.extractall(target)
    root = target / "KeyAnt-0.6.97"

    def git(*args, data=None):
        return subprocess.run(["git", *args], input=data, cwd=root, check=True,
                              stdout=subprocess.PIPE).stdout.decode().strip()

    git("init", "-q")
    git("config", "core.autocrlf", "false")
    git("config", "core.filemode", "false")
    git("config", "core.longpaths", "true")
    git("add", "-f", ".")
    for old, new in zip(VERSIONS, VERSIONS[1:]):
        patch = PATCHES / f"KeyAnt-{new}-da-{old}.patch"
        git("apply", "--whitespace=nowarn", "-", data=patch.read_bytes().replace(b"\r\n", b"\n"))
        if new in TREES:
            git("add", "-A")
            tree = git("write-tree")
            if tree != TREES[new]:
                raise ValueError(f"{new} tree mismatch: {tree}")
            print(f"{new} OK {tree}", flush=True)
    print(root)


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("archive", type=Path)
    parser.add_argument("new_directory", type=Path)
    args = parser.parse_args()
    restore(args.archive, args.new_directory)
