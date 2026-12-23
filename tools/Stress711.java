// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.keyforma;

import java.time.ZonedDateTime;
import java.util.Locale;

/** Offline check against the compiled app classes. No Android account or IO. */
public final class Stress711 {
    static int checks, failures;
    private static void expect(Object expected,Object actual,String input){
        checks++;
        if(!expected.equals(actual) && failures++<8)
            System.err.println(input+" -> "+actual+" (expected "+expected+")");
    }
    public static void main(String[] args){
        var now=ZonedDateTime.parse("2026-12-31T23:57+01:00[Europe/Rome]");
        for(String when:new String[]{"domani alle","domnai alel","doamni ore","domani allle"}){
            for(int i=0;i<1440;i++){
                var expected=now.plusDays(1).withHour(i/60).withMinute(i%60);
                var line="di passare in farmacia "+when+" "+String.format(Locale.ROOT,"%02d:%02d",i/60,i%60);
                expect(expected,ContextAction651.date(line,now),line);
            }
        }
        System.out.println("calendar "+checks+" failures "+failures);
        String[] times={"tra mezz ora","fra un quarto d’ora","domnai","lunedi","martedi","mercoledi","giovedi","venerdi"};
        String[] fixed={"tra mezz’ora","fra un quarto d’ora","domani","lunedì","martedì","mercoledì","giovedì","venerdì"};
        String[] prefix={"Arrvio","Ci sentimao","Ci vedimao","Possimao partire","Ti chiamo","Arrivo","Ho fatot tutto","GRAIZE"};
        String[] corrected={"Arrivo","Ci sentiamo","Ci vediamo","Possiamo partire","Ti chiamo","Arrivo","Ho fatto tutto","GRAIZE"};
        for(int i=0;i<prefix.length;i++)for(int j=0;j<times.length;j++)
            for(String suffix:new String[]{"!",".","…","?","\n",", d’accordo?"," 🤝","."+"\n\n"})
                for(String post:new String[]{""," @domnai"," https://example.test/graize"," #graize"," ABC-123"," graize@example.test"," 001502"," gRaIzE"}){
                    String raw=prefix[i]+" "+times[j]+suffix+post;
                    String target=corrected[i]+" "+fixed[j]+suffix+post;
                    expect(target,TranslationText711.prepare(raw,"it"),raw);
                    expect(target,TranslationText711.prepare(target,"it"),target);
                    expect(raw,TranslationText711.prepare(raw,"en"),raw);
                }
        System.out.println("total "+checks+" failures "+failures);
        if(failures!=0)throw new AssertionError(failures);
    }
}
