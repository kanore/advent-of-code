import java.util.Map;

public class App {
    public static void main(String[] args) throws Exception {

        int res = 0;
        // for (String s : input.split("\\r\\n")) {
        //     res += findFirstNumber(s) * 10;
        //     res += findLastNumber(s);
        // }

        // System.out.println("Res 1: "+res);

        res = 0;
        for (String s : input.split("\\r\\n")) {
            res += findFirstNumberOrWord(s) * 10;
            res += findLastNumberOrWord(s);
        }

        System.out.println("Res 2: " + res);
    }

    public static int findLastNumberOrWord(String line) {

        Map<String, Integer> numbers = Map.of(
            "one", 1, "two", 2, "three", 3,
            "four", 4, "five", 5, "six", 6,
            "seven", 7, "eight", 8, "nine", 9
        );

        int last = -1;
        boolean founded = false;
        int tmp = -1;
        for (int i = line.length() - 1; i >= 0 && !founded; i--) {

            int val = line.charAt(i);
            int valInt = Integer.valueOf(val);
            val = val - '0';
            // in case is a number
            if (valInt >= 48 && valInt <= 57 && !founded) {
                last = val;
                tmp = i;
                founded = true;
            }
        }

        // checking if is a word
        for (Map.Entry<String, Integer> entry : numbers.entrySet()) {
            if (line.lastIndexOf(entry.getKey()) != -1 && line.lastIndexOf(entry.getKey()) > tmp) {
                last = entry.getValue();
                tmp = line.lastIndexOf(entry.getKey());
            }
        }
        return last;
    }

    public static int findFirstNumberOrWord(String line) {

        Map<String, Integer> numbers = Map.of(
            "one", 1, "two", 2, "three", 3,
            "four", 4, "five", 5, "six", 6,
            "seven", 7, "eight", 8, "nine", 9
        );

        int first = -1;
        boolean founded = false;
        int tmp = -1;
        for (int i = 0; i < line.length() && !founded; i++) {
            int val = line.charAt(i);
            int valInt = Integer.valueOf(val);
            val = val - '0';
            // in case is a number
            if (valInt >= 48 && valInt <= 57 && !founded) {
                first = val;
                tmp = i;
                founded = true;
            }
        }

        // checking if is a word
        String tmpString = "";
        for (Map.Entry<String, Integer> entry : numbers.entrySet()) {
            if (line.indexOf(entry.getKey()) != -1 && line.indexOf(entry.getKey()) < tmp) {
                first = entry.getValue();
                tmp = line.indexOf(entry.getKey());
            }
        }

        return first;
    }

    public static int findLastNumber(String line) {

        int last = -1;
        boolean founded = false;
        for (int i = line.length() - 1; i >= 0 && !founded; i--) {
            int val = line.charAt(i);
            int valInt = Integer.valueOf(val);
            val = val - '0';
            if (valInt >= 48 && valInt <= 57 && !founded) {
                last = val;
                founded = true;
            }
        }

        return last;
    }

    public static int findFirstNumber(String line) {

        int first = -1;
        boolean founded = false;
        for (int i = 0; i < line.length() && !founded; i++) {
            int val = line.charAt(i);
            int valInt = Integer.valueOf(val);
            val = val - '0';
            if (valInt >= 48 && valInt <= 57 && !founded) {
                first = val;
                founded = true;
            }
        }

        return first;
    }

    static String input = "hcpjssql4kjhbcqzkvr2fivebpllzqbkhg\r\n" + //
                "4threethreegctxg3dmbm1\r\n" + //
                "1lxk2hfmcgxtmps89mdvkl\r\n" + //
                "sixbfjblhsjr3\r\n" + //
                "soneighttwo39ktl132\r\n" + //
                "sqd1fivenfsmpsmjtscfivedzxfhnbbj8six\r\n" + //
                "9oneonetwofiveseven42\r\n" + //
                "7mhpslddjtwo9sixkzdvqzvggvfoursdvd\r\n" + //
                "onetwothreextbtpkrcphhp4kfplhqdvp9\r\n" + //
                "89l991eightttxtj3\r\n" + //
                "7znvzpdnnnfsevennrvlhseven16b\r\n" + //
                "5eight8579\r\n" + //
                "6twotwo18eightthreeeight\r\n" + //
                "5fourthreesbgsix6two\r\n" + //
                "nineoneh841dxnrvcmtwo\r\n" + //
                "9one7three9kbrdcdeighttqmgg\r\n" + //
                "vsrsixfiveninestndvtfqmr7\r\n" + //
                "six5eight\r\n" + //
                "prvdoneqmsnstjgq7bdshdninenine9\r\n" + //
                "3715nineeighthxnqxhg4ch\r\n" + //
                "zvdhmnvnineqjghs93bmmxrtxhrvsksqgfive\r\n" + //
                "6hznsq5qjcjsvgnl\r\n" + //
                "51gzmkn5\r\n" + //
                "2rscfiveonetwoonexndftfive\r\n" + //
                "5gkxjcskc89eight\r\n" + //
                "onethreeoneeightqskd4zhr\r\n" + //
                "8dnkzpsfzrqljhkx6one\r\n" + //
                "threenine41tczlqlsjjrkhsjm3jqhgscgspx\r\n" + //
                "sevennine4dkkqrrjcpfourckzxj71one\r\n" + //
                "nineseven2sixnineqd\r\n" + //
                "eight72threefivefour9onefive\r\n" + //
                "gprffive3kksp\r\n" + //
                "qcl27four4\r\n" + //
                "sfdreight4ninesix5\r\n" + //
                "1756gvjdggpchc9\r\n" + //
                "threerzcxhlvdjkhtlxlg6ninetwonine1\r\n" + //
                "thnine5\r\n" + //
                "twoninejxxm1one\r\n" + //
                "nc73threetwoeight\r\n" + //
                "s2sixbnsmngsclg\r\n" + //
                "6tplzllbthreecljqhtgqlkxnl\r\n" + //
                "4four4\r\n" + //
                "ntxmgvkm9\r\n" + //
                "5fourslt8gqdrdsseven6six\r\n" + //
                "fourfour26\r\n" + //
                "263eightfivefthkfxfxnfms2\r\n" + //
                "716\r\n" + //
                "twodgksqsdtrsrpeight8five1\r\n" + //
                "jdhtxp1nine8jrxrrkc12six3\r\n" + //
                "2gmmtgzstg1rbsix\r\n" + //
                "threemhmfivevg6sixlppbjmmninej\r\n" + //
                "9eighthvxnlvthqjtpsjnleightwokq\r\n" + //
                "three8threeeightmcnvlmj7\r\n" + //
                "sixmn5\r\n" + //
                "8jctlksix\r\n" + //
                "fkrxrsseven6dcxzhdmvtg\r\n" + //
                "sixxgrnqk8qvgrqbs\r\n" + //
                "skprzqrt3h65eighteightdlpljhnjdp\r\n" + //
                "onelpfdt669hrzninethree\r\n" + //
                "3ninehgveightzppzljfourfour4\r\n" + //
                "838onejonehznckplj5nine\r\n" + //
                "lrdtwo61\r\n" + //
                "niner5kqzqg\r\n" + //
                "4eight8seventwo3\r\n" + //
                "fvbrtpbcfive24\r\n" + //
                "twoczldjcsix1six\r\n" + //
                "9fourklmzjmnlgtvh\r\n" + //
                "five7nine2nvjbprppthnine8\r\n" + //
                "tmht6mfjnnpznrv6jscqfjxkvtgklmprsix\r\n" + //
                "svpqzpj9sixsixxnvbprh1\r\n" + //
                "eight8two47g11\r\n" + //
                "7qxbfj5c\r\n" + //
                "2hzcmzl7\r\n" + //
                "4gbkshmmksfseven\r\n" + //
                "8sevenone\r\n" + //
                "oneseven1three\r\n" + //
                "9three2fjldqmdhv\r\n" + //
                "3vfsqqzrpzq38twotwondxrc\r\n" + //
                "sixbgz1four\r\n" + //
                "trzvzjzeight7sixdgq41\r\n" + //
                "94rj2\r\n" + //
                "twofour3tkjjvjsfourz3\r\n" + //
                "cxtgfmqddm9five61f\r\n" + //
                "ninesfvfmrk7vrgddhzvh11onethree\r\n" + //
                "zhdbmjhsfv5nkkllpthree88seven\r\n" + //
                "69zlsvkk2six\r\n" + //
                "576dqcspgvd\r\n" + //
                "7flqjn9\r\n" + //
                "eightqxsix4fiveeightfive\r\n" + //
                "oneeight9onemll8ccgrrqvrp\r\n" + //
                "7qdscnine5two\r\n" + //
                "eightfive5threekkrb741xgnndtvzd\r\n" + //
                "6xpdgng622cplsixone\r\n" + //
                "ninesix4jxxgjppthree9six\r\n" + //
                "87sixtwotcjlss\r\n" + //
                "njlfxvcxbpmk6ttdng\r\n" + //
                "sevenzcprvz4eightnk6ninefourtwo\r\n" + //
                "2twomvdjvrhrsgrqhp\r\n" + //
                "eightonehtmvfvxeight2onettnkt\r\n" + //
                "ngbtlr8five5fourtwotwojsdl\r\n" + //
                "39sixthree9\r\n" + //
                "4ntgdsbshd32\r\n" + //
                "ninetwo5htqnmctjkxrttgtdfone\r\n" + //
                "bckgxxpreight4eightbpchtxv8seven\r\n" + //
                "twoeight2sxnxsfkxqkbsix\r\n" + //
                "one8kjtgoneeightsdcmrllcfiveqxsj7\r\n" + //
                "gsfmgl4one43\r\n" + //
                "zthm8cmmb83twotwothree\r\n" + //
                "seventgd6\r\n" + //
                "sixphptdkzcqsixlgztbffhs5\r\n" + //
                "2onenine9sevenonefourfvd\r\n" + //
                "1djkqqd\r\n" + //
                "slfldflseven6five85tvxbzvmjvjhpbnqtfxtvcfc\r\n" + //
                "six2kseven\r\n" + //
                "seven7464\r\n" + //
                "zcslbttpgk3foureightone5\r\n" + //
                "4oneone4453\r\n" + //
                "fivex6lz\r\n" + //
                "zceightwobvhfqqzngtctgsq3rjzmtnmbx7xtc\r\n" + //
                "zxrxseven7ncr5m4\r\n" + //
                "7ninelzrrzmlfourpssbjpkckj9\r\n" + //
                "6vbrpprjfive3twovfklfh7\r\n" + //
                "9cgkqfgccl5fivezlhcfgvm\r\n" + //
                "bttvvjkgp6clntnrksthreeeight7\r\n" + //
                "threesix8eight4foureightkjxjfgxlcfqnh\r\n" + //
                "three5foursevenlhlmrzrdvxthreeglfvksgmxlrz\r\n" + //
                "c48seventhree\r\n" + //
                "sevenddgcqkgkr9fourppxqzpqxpkzjpcc51rh\r\n" + //
                "3rn2zhhth\r\n" + //
                "628nine\r\n" + //
                "seven86four\r\n" + //
                "7bdqmrbdnzbnine\r\n" + //
                "nine621rlqzseven\r\n" + //
                "73two\r\n" + //
                "rnbchhfk6884fivejtr5twonet\r\n" + //
                "qpjlhpnxpnszsrgglpnlclml5qone\r\n" + //
                "3threeninesixdsdsjvz\r\n" + //
                "vmeightbtzkbvdjbcqsx5mfqft8sevensl\r\n" + //
                "jzvqqfzxrbfbhonetwo2knrhfl\r\n" + //
                "1hjkmdchmone2twotwosix\r\n" + //
                "sixseven9\r\n" + //
                "9two8zlkph\r\n" + //
                "7twoz\r\n" + //
                "ninergqldrlxvn148zdpvgdrptvpg9nbbhgk\r\n" + //
                "szcspm5sixtwovtrmvrthreefour7oneightqqj\r\n" + //
                "foursixthreetwo7vjjdgcqrbh7\r\n" + //
                "qgqhpnkzgrfivenine7foursixlgqcxzkcjr\r\n" + //
                "phhljpb4zsixpxt22four3\r\n" + //
                "twogjbhrdrnl9six\r\n" + //
                "znbkscjpxnjzninesevenjnkdvckhgtwo5five\r\n" + //
                "xfkgbhrrpckrftonenxghthree2mz\r\n" + //
                "fivefdgxmb894ztnrljrr7kxzrvlxjcq2\r\n" + //
                "nqblpkxmzcnhplrhcpv4\r\n" + //
                "tq3nine9\r\n" + //
                "bqxh6nine57\r\n" + //
                "nine5fgvfmthreethree2\r\n" + //
                "2bqvhb79rrczpptxbb4lmcdgkqm6\r\n" + //
                "seven1eightnine3seventhreeeightlcsspsb\r\n" + //
                "one7llljbvzngchlnineoneeight\r\n" + //
                "dcztsfgsix8sixjlghbxslpd\r\n" + //
                "4v365\r\n" + //
                "5fiveqsgkf63fivefmp9seven\r\n" + //
                "2gpnfjrnmcvjfninelmdzkvrmkjqvcp\r\n" + //
                "2lznfour1threerqjtphnine\r\n" + //
                "nzvvxdbb8cpxjdlqxxfour\r\n" + //
                "joneight9nlqrzbthreeonenine\r\n" + //
                "four5hhnbcc8eight4eightbvhsfktmk\r\n" + //
                "sixfpnzsixgksix2s\r\n" + //
                "9onefmkkgvzlzqpl7eight5\r\n" + //
                "p8vceight1\r\n" + //
                "dnkzmnvffthreefive7sevenxthdvzxxg\r\n" + //
                "nine4seven38mbhpcdfour\r\n" + //
                "4seventwo7nine\r\n" + //
                "tqxhpxmgllzvbxlfvrmvsgkk3four6\r\n" + //
                "xgvvninensvnjhglfng8ninefive\r\n" + //
                "threecqccjxnfournineeight7\r\n" + //
                "fkone9bstvjhmrzh9qfhnxdld1\r\n" + //
                "72gxqrns94\r\n" + //
                "8xkqjdvone1339dgdzj\r\n" + //
                "61zvcqrbdlgfivefourdcvpfpspbgxsmjbmblkz\r\n" + //
                "4ninethreelbjtv89xnrt\r\n" + //
                "honeightfivegjbghjfbvlv78vcg\r\n" + //
                "sixjg5dbhkr2sevenjsbrvfv\r\n" + //
                "6onenineone\r\n" + //
                "688ninetwo\r\n" + //
                "7tworbz\r\n" + //
                "jthreesixsixfive7fiveseven\r\n" + //
                "slnsnqn1glrhtrltdlvqmmgfrvckhkbxtsixxjlzqh\r\n" + //
                "msj8\r\n" + //
                "pqz759rdgv2fourfjvdqvtn3\r\n" + //
                "gscbthreethree3five7five68\r\n" + //
                "3seven2\r\n" + //
                "5llpcgxpcv85d39qqkxltchpc\r\n" + //
                "2vflrsvfive7hnkmgfvnnsqz\r\n" + //
                "7lfdthreegbkqsevenninefive5nj\r\n" + //
                "3dsddfournine\r\n" + //
                "2gghdftbmm9three\r\n" + //
                "jnfxg762\r\n" + //
                "pgrzbonenine3eight959nine\r\n" + //
                "4phpncp2six\r\n" + //
                "hvdvhprnsplknvdqlx9eightgcxvphpv4687\r\n" + //
                "5ninembmxsppthreefour3\r\n" + //
                "tworgvxntpjhr7xftlhponehzqdggmbhp62\r\n" + //
                "sseven5two\r\n" + //
                "rhtzskrlvtmzgkszone1eightone\r\n" + //
                "1tjrchtrxknstbmxh2zdpglqsxpdbnx4\r\n" + //
                "8vvpsixbjxxkxclxchjvlvvqqdspqrgh\r\n" + //
                "2six1gfzlrvxgfntqhjqd\r\n" + //
                "8onenineeightsevendfhgbbmc1\r\n" + //
                "six12three81vfive\r\n" + //
                "four153one\r\n" + //
                "1dfbkfpnqvthreemqzlvcvdnsxgfourtwovhmf\r\n" + //
                "tll5xhqgfvq1hsphkgclrzhmlsqeight8\r\n" + //
                "2three9sixkprzkzrdzjndjtptbmbsfjzplss\r\n" + //
                "36onepntjtvpjfour4eightnine\r\n" + //
                "8t2ninefour6sixjx\r\n" + //
                "gpnfthree16xj8fqx8n\r\n" + //
                "seven42eight5pzxvx\r\n" + //
                "6ninefour\r\n" + //
                "zrmgttjv3vtnlmrkdtjgsdhc\r\n" + //
                "8plhvcl8sblzgsd\r\n" + //
                "one77phjchvd5six\r\n" + //
                "6gfour8bvgcxsrslrqf\r\n" + //
                "36jllpvdrzqkdjvcts1fjkbfttbeightseven\r\n" + //
                "4nine663mjtdlmqqrvsxnlhcz3six\r\n" + //
                "ftzqhxjvstrz18threepzrjkkqxrd4\r\n" + //
                "mtbvkvsq38rzk\r\n" + //
                "xtldnjzthree7\r\n" + //
                "3eightfive83nine32\r\n" + //
                "3qpdkkdfxgvlktkkbtptnzqnzxl7four5\r\n" + //
                "nine97eight212\r\n" + //
                "mcvj6\r\n" + //
                "sixninefkgntpsboneskphgqmvfq81\r\n" + //
                "six7mdntzshzr6two81bklxmvcv\r\n" + //
                "qs7ft\r\n" + //
                "fiveqzpcskcrlninebnkvgthreengfbfhln3sevenfour\r\n" + //
                "spjqtwo4seventwo\r\n" + //
                "8fqq\r\n" + //
                "4eightgltkrzs64spgdrhf35\r\n" + //
                "ffckrhfjb9\r\n" + //
                "lv128sixninefive\r\n" + //
                "6th\r\n" + //
                "sevenfive19eightninenine9seven\r\n" + //
                "jhmfcj6foursevenmszfjthree8gkpdpnnxbhj\r\n" + //
                "8gvjzvvthreeseven33\r\n" + //
                "threexnfjlnkmkt9seven949sixgsfdkzzk\r\n" + //
                "eightvfdjxhcvonebnzhrrqpvxdmnqxtzf7tzl\r\n" + //
                "fivesjkthreem6twokhdrsk1hz\r\n" + //
                "641pqhdbzk99onetwofour\r\n" + //
                "sevenxsskzhcppdthree48\r\n" + //
                "2two49qcnine\r\n" + //
                "sevenseventhreemqcgvbr8onernnone\r\n" + //
                "rkclvq4seven446dkjfpgtseightwobc\r\n" + //
                "two11pzzzxlqqqnfxxqg\r\n" + //
                "5911four4three6six\r\n" + //
                "7jsvdgx\r\n" + //
                "dvdffj2\r\n" + //
                "8fourfourdbrbbnsjrzhj7\r\n" + //
                "pzkckdkmfonefivetwozmdxrdmztwo6xd\r\n" + //
                "48sevenninexqglbmcnbgsdtjtkcp\r\n" + //
                "nine4rbbnhlbmfseventwobqbrpvqssxcxqsmcg\r\n" + //
                "7lgzfznxpspthreedgreightwopmf\r\n" + //
                "zmlhnk9bhtdqmxzvgdssixtvvrkpznvjpn\r\n" + //
                "11five16snqbrtqbx\r\n" + //
                "gnvmgninenine83\r\n" + //
                "onehnmbqdhtpmone29vhhxsxzkrnsix\r\n" + //
                "9dpcdfxp3qtcktbbxglrfp2dsjdhbdncbtxj\r\n" + //
                "fouronezh9ninethreenine\r\n" + //
                "6lrbthreemplnineseven\r\n" + //
                "five6onefourthree\r\n" + //
                "3twoseven\r\n" + //
                "8sixxtmqfxnp234twohsfr\r\n" + //
                "6seven5ninenine3\r\n" + //
                "sevenfivectsglsqstxjmgdsjrzfveight7\r\n" + //
                "four9sevensixs7onergssqzfmbvbspmr\r\n" + //
                "jjeightwosix9fklkfxrfhjxksznine\r\n" + //
                "39six\r\n" + //
                "ndbbqgqf3gvzczcdkpzxlxfjshr9\r\n" + //
                "fourxmnjvrbkln8mnzvpthree5\r\n" + //
                "foureight94\r\n" + //
                "ztjplxlksevenseven8ktlb\r\n" + //
                "94ngctc1hnvkpgxnmxxsp1\r\n" + //
                "qchqnmstcsevenmkkmkxltzjtfsc798\r\n" + //
                "97zkqgmsfive8\r\n" + //
                "nqkjxjvvb7nqbgtr45sixsixgczfive\r\n" + //
                "pvrjzqpfoureightfivetwo4zcmmcffnlthree\r\n" + //
                "xktoneighttwoqljrsctbzxxqjtwo1ftsjczrsevenzqcdxtnktwo\r\n" + //
                "eightjbxnnhscg5seven\r\n" + //
                "gpjxfmgpdcmbc6\r\n" + //
                "six1two9\r\n" + //
                "g8fivethree\r\n" + //
                "kv5nine9fzkvznlfive\r\n" + //
                "1ts86\r\n" + //
                "75five6\r\n" + //
                "threepbhr81\r\n" + //
                "ninek2xhmcmtnrf\r\n" + //
                "eightkntlndvjskzfour5c\r\n" + //
                "threehpg7kgnjkgqzs87\r\n" + //
                "4bnnpbgqpmfour2rjpthreeqmjrb9four\r\n" + //
                "four24three\r\n" + //
                "2chsixsixqfcksfpqbt\r\n" + //
                "2ztjdqjr4kpbxmcdpd\r\n" + //
                "xfive79two775eightwohm\r\n" + //
                "cpcjzmltqbtljgqqvnine78three\r\n" + //
                "5sevenl\r\n" + //
                "6tqsvxbbqx\r\n" + //
                "two9zkvfcllbpmmsscvn2fivecndc4\r\n" + //
                "zqmz46fivejfljvptwosix\r\n" + //
                "4zmhnjftwo1qmtqnhbtt\r\n" + //
                "sixsevenlknss2gzcvfshvfpkfcq9four6\r\n" + //
                "81mjbktphdjfv6glzl\r\n" + //
                "five6cpctwofiveccsvlshnj\r\n" + //
                "three8lninexhlqmrhm\r\n" + //
                "225onecrjvgckdbk6\r\n" + //
                "nine154fivemtgvpfnlgx\r\n" + //
                "rtmpvkpdtgtm67five\r\n" + //
                "seventmcrfpsfpx9seven9five1seven9\r\n" + //
                "rpftkjkhfive858mgjjgcpcsevenxrjfsxrr\r\n" + //
                "kvcthrfkcjvq3659\r\n" + //
                "kxnbtm5\r\n" + //
                "three7mmqmcpkz7sixhpzsxpknszbdr\r\n" + //
                "nine92csvcxhcr7\r\n" + //
                "7fouronefive6qfml9eight5\r\n" + //
                "489hdvzxfsgjngkzkdvfiveone3\r\n" + //
                "6sgnbhjqqxqeightgmvtqdcfivesix\r\n" + //
                "dfphtx3\r\n" + //
                "four8mcrszfpbbsjdmqpkjdgftqhskp9\r\n" + //
                "7763tqbgpfltbrcgm6\r\n" + //
                "9onevrnmrhtb5onethree3zbpdfznxbkbscjtjb\r\n" + //
                "pninethreetwo76tclssnpz\r\n" + //
                "9fournine\r\n" + //
                "63nxvsmhbngseventwosix\r\n" + //
                "djnine3jzghptvbpbseven9\r\n" + //
                "2six16one\r\n" + //
                "4eight2\r\n" + //
                "four85nzfour69one\r\n" + //
                "6625lbssixkrxsfshjp\r\n" + //
                "2133eightzmfxcrlhngthree\r\n" + //
                "four7fcszmcs\r\n" + //
                "gtfqrjqxkxjkblfstrcszcrz3one1mjhbv\r\n" + //
                "vbpseven2four\r\n" + //
                "2bngj8rdxvdcxdvj7four\r\n" + //
                "2pqnineeighttworps\r\n" + //
                "twoszzrbzlqb8sixq\r\n" + //
                "six54bgrpn\r\n" + //
                "17five\r\n" + //
                "8threefrvhj19fivethree42\r\n" + //
                "eightltpcssixtwoxms5ghf\r\n" + //
                "sevenonefive57mdpqbsdttdxxzctcqonethree\r\n" + //
                "threersqkhmgbsnlszskhslp57oneightlm\r\n" + //
                "six9threerzdsfkzj\r\n" + //
                "rskvrvxrxntspzstworpxfxqjrvnmhgsvcdthree21zvjlxd\r\n" + //
                "3gdkcg\r\n" + //
                "vvvxkxhzeight295seven\r\n" + //
                "1hqzbfzdzrbnz3x6\r\n" + //
                "9fiveeightpvjpvdrl\r\n" + //
                "7jcgbkthree3pqxlsixfour\r\n" + //
                "rxeightwonineqntwocpstsl3rtfbzzf5\r\n" + //
                "trlsqtls9nxstgtnthree89\r\n" + //
                "glxnkkssflcttone73\r\n" + //
                "3drvbgb8eight\r\n" + //
                "4937fouronemnqb\r\n" + //
                "63vjtwo1fourcmvkmzpcsh\r\n" + //
                "four8119sixonedjmsqnxtwo\r\n" + //
                "296544\r\n" + //
                "ninefj3\r\n" + //
                "three4ninefour8two\r\n" + //
                "fiveninethreethree3jss8lzlk\r\n" + //
                "gsjfrnhggktwobcnxfp96bt\r\n" + //
                "27onerbtz4fourfour1\r\n" + //
                "88three6five\r\n" + //
                "ffckjftkbrxfvzphmx4\r\n" + //
                "2nqbxnqhxonesevengsxfspghjnglnl2\r\n" + //
                "7hqtrhpdtnrhjx1sixeightknhzpmt\r\n" + //
                "five29xb1xhdf6bxbxptxfnrmmvn\r\n" + //
                "2sixmmdkrzkgmvjvp1six9four\r\n" + //
                "414fournine2kcjss\r\n" + //
                "7kgb5twonine\r\n" + //
                "66five3threerhx\r\n" + //
                "qzh9\r\n" + //
                "ninexsdkngnzffourljrhrsrkx9sevenseven\r\n" + //
                "five6eightninetnonesix\r\n" + //
                "6prgtmxjlztstbkcfour\r\n" + //
                "th9\r\n" + //
                "jmtgprnslgn5\r\n" + //
                "7twoeightgngmcqnpd\r\n" + //
                "92eight8\r\n" + //
                "twolvxlvg57\r\n" + //
                "3ninethreeeightvgvbnk2f\r\n" + //
                "nsmeightwo8vjbgfhhrsixoneclzeight\r\n" + //
                "9sixeight3nrbxqhtgskeightvmh8\r\n" + //
                "threelsqvpd99chmlmtj\r\n" + //
                "xeightwo8\r\n" + //
                "5pjjjkxxkfourjvgshnffjfjzd4\r\n" + //
                "1px\r\n" + //
                "three8twoneh\r\n" + //
                "sevenfivephvqsqrzl524\r\n" + //
                "2seven3\r\n" + //
                "five45pktjrjnckjsixninezrcjxdrsmdc\r\n" + //
                "rxgxctwobtwo9ngbrhfjhqc\r\n" + //
                "six153bq\r\n" + //
                "2qltqxkzeightonevxhsbglxk\r\n" + //
                "hjpltpcf1blmcfourtwonine467\r\n" + //
                "42five9eight\r\n" + //
                "sixxhlfqh1ttp\r\n" + //
                "threetwosgbvsprq7j5threelcbx\r\n" + //
                "npgrkbnhbsmpbnshg46\r\n" + //
                "ninenine9five8m\r\n" + //
                "pjdxpnddndfiveqjlsp5dtlstrlz\r\n" + //
                "tvc57krtsmhqqvfqxfpjkfbbddpg3five\r\n" + //
                "1jkcfxpgmeight4qmhxrxjlghjsgnjptltvtwones\r\n" + //
                "eightkpgvbmlpfmrpfncnlb6rtltdbk4\r\n" + //
                "3fxcmvxfivemntgvphgsspeightzsdjdrpxnlxs\r\n" + //
                "shsdpncrxhlxsevenmkjpznnkdjr5fournine\r\n" + //
                "four8qdrjtt1eightnineonefour3\r\n" + //
                "three82gnpljsnbcn5\r\n" + //
                "1ggfivethreefour75\r\n" + //
                "one6vhx\r\n" + //
                "5fivetwo2529\r\n" + //
                "six2b2\r\n" + //
                "fourninefiveseven9\r\n" + //
                "fourfvrglnpdqfhsnine6zpsccbone1h\r\n" + //
                "1eight8mzdtwofour\r\n" + //
                "8eightwoq\r\n" + //
                "ninesixfivecpmlvqkk9three\r\n" + //
                "kgcmvpjvjbmnqbstwo45fiveoneightqhn\r\n" + //
                "xjrcgdblffour5onefive\r\n" + //
                "hqtxjnineqngjvsfour4gbt2\r\n" + //
                "9sevenlxzlrvzln\r\n" + //
                "brcptklplkfj1vqdpbvbdsix96\r\n" + //
                "four9oneldsvbfivesix\r\n" + //
                "145tdpvphfbqknine\r\n" + //
                "ljflbdvxqhvmtsevensix4eight\r\n" + //
                "6onefive8zlplrvfour\r\n" + //
                "6mzhddbtg8sevennine48rnc\r\n" + //
                "fivesix3fivehtpdghxhm62\r\n" + //
                "87123\r\n" + //
                "fivethree43seven5pztchmt\r\n" + //
                "onegzqbbzm6vpm5\r\n" + //
                "952eight\r\n" + //
                "6four2srtnppsttwoninegvhctmqftp\r\n" + //
                "5threethreeqxvspthn612phhseven\r\n" + //
                "73four35pgtvz\r\n" + //
                "5four29\r\n" + //
                "79fiveeightone1\r\n" + //
                "bgblfdstmvbsgsjgn281sevenzlrpmtxbeightwohcq\r\n" + //
                "9sixpqttnvjmlscone5\r\n" + //
                "6threesfourfivebkkx\r\n" + //
                "fivesixsevendlmldl3\r\n" + //
                "bqvpfzghfoursxbndvlxzgbs5eighteight\r\n" + //
                "fbmcgpz83pztlsevenmjbxbpcxx\r\n" + //
                "three61rrthjdzs\r\n" + //
                "8mx57sevennines7\r\n" + //
                "3rmcfbldjhtcfhfnqsixkkpclcb5z\r\n" + //
                "ttsm16gzcqninetzkjzcrmcbkrn\r\n" + //
                "qkvonetwoseven486\r\n" + //
                "lnqnbkpsix84\r\n" + //
                "5sixrzl1hlgjcnzxsevenone7\r\n" + //
                "99hcznvbnbnhssk\r\n" + //
                "2cccbmqtzkfivenine7gnhjvcg5\r\n" + //
                "8gxkkrgnpsx38kbxeightwonzm\r\n" + //
                "8kdv\r\n" + //
                "pmxninecqeightfour1bgpqrrkjnhjfhtn\r\n" + //
                "nineseventwo6nine\r\n" + //
                "fpftlgd33sevenseven417\r\n" + //
                "fourt3fivethree\r\n" + //
                "tfive8jzbjf5nkvttwonzpbplthc\r\n" + //
                "41nineninethreeone8two\r\n" + //
                "31mdlfvreightwotr\r\n" + //
                "6twosixsixjlmcdqrpjthree4four\r\n" + //
                "g2\r\n" + //
                "eightjjzh3ntlglxxpmcdrfnvkone\r\n" + //
                "ht6\r\n" + //
                "eight9threehmbfnsjtpl5threergldqjfjheightdhbz\r\n" + //
                "vssqqrmvpnpjthreetwo8bhbbrfckmzvbc4\r\n" + //
                "klgl8nntkkvhsixsixfour47fivetwonel\r\n" + //
                "ttwospnvbcr2ktkzcmftpfqxbbrfjxpxthree\r\n" + //
                "six7jcfjpjt6lgclnzonebzlbfsdbgbpzdkhx\r\n" + //
                "six824czjxvvkghdvzbzql6\r\n" + //
                "vfivecjlm8seven\r\n" + //
                "fiveeightcrn6ldxqdqxkvntwo4\r\n" + //
                "lzcqrfkct4ninesixfour5onenjqx\r\n" + //
                "ninenine1ttjjjmvrbs\r\n" + //
                "4xcmqggjhts\r\n" + //
                "8nkd1six\r\n" + //
                "mldzcxznine4seight\r\n" + //
                "eighthdthqc56\r\n" + //
                "zhjffivefshkbqttwo5\r\n" + //
                "lgngmclkjjvhncffivetwo5stcjnzlfjb2\r\n" + //
                "glpflvjx6\r\n" + //
                "one863sixfivenineninejrbvqlz\r\n" + //
                "9fttbspxxtgbeight\r\n" + //
                "sglfjndn8mcfcftwotwo\r\n" + //
                "fxzsrvxhpvkseven3fivejmtjlpmb\r\n" + //
                "9kphnine31ddxztph\r\n" + //
                "s39lffour3lkdbrks\r\n" + //
                "3fhhth5hgsmh8vqspmmqcteight\r\n" + //
                "6sevenhtclc\r\n" + //
                "26njgdfive7onejtglghzlj\r\n" + //
                "kktgkzfcpd6nlfcvxvvfnine\r\n" + //
                "8ccnhdd4czfgsevennineqszfqd\r\n" + //
                "onefour194xkj9eight8\r\n" + //
                "onesixkvjr52\r\n" + //
                "eightfive1rnrqjbfdck9hp8klq\r\n" + //
                "five69bcg\r\n" + //
                "threefivet136pfivefive\r\n" + //
                "seven7mhdhlhnmghklbbjcbseven93mgltsvnbx\r\n" + //
                "9762threefive\r\n" + //
                "ctdssd25qnrztptmr\r\n" + //
                "13fxdptkcgmxjfdccgcrj545gfzdlmcrpp\r\n" + //
                "sixjrlmbcfournrsvjltwo5sbbvsfxsr5\r\n" + //
                "grkkhhpmx9\r\n" + //
                "vbvmkmxnmvdxfive8jd\r\n" + //
                "41141722\r\n" + //
                "91xngpn3sfjkkfmjnthree\r\n" + //
                "zxsix17brp7twotwo\r\n" + //
                "nine39six6\r\n" + //
                "llq7\r\n" + //
                "83threethreeeightninethree\r\n" + //
                "svdbjstvsix6zqbppsfour\r\n" + //
                "two76fxzdss3sevenzg9htmnflgq\r\n" + //
                "fourtwotwo2ptb\r\n" + //
                "cbrv9\r\n" + //
                "vrvdvq1psq2fourgvmqk\r\n" + //
                "42sevendmdsonetwom75\r\n" + //
                "fourhxr4ntppb\r\n" + //
                "14btwo18\r\n" + //
                "vzx8two\r\n" + //
                "3sdmnlqsqkb9324xfdhptnine\r\n" + //
                "6n4\r\n" + //
                "5twoltmoneseven\r\n" + //
                "xmqdjlz5seveneightonetwoseven9\r\n" + //
                "7three4eightzxlgpxhnrb4667\r\n" + //
                "5nine39eight\r\n" + //
                "one1twojxjnb\r\n" + //
                "eightkmlhjvhhgd5pqkblcr\r\n" + //
                "jddsgdgdf16231sixmzfnpgvnqp\r\n" + //
                "hgkss234five691\r\n" + //
                "kxzvnbnnine3n438xrt\r\n" + //
                "lhnfour9\r\n" + //
                "fourrqktqhglbh3sevensevenfive89\r\n" + //
                "xdrtgjlstwothreeqdhnpxhqtjkldfcbkqgxmlktfour7\r\n" + //
                "fqoneightftbxksztshxssevensq1\r\n" + //
                "3rtsnzspqrrqsfive\r\n" + //
                "213\r\n" + //
                "nine6three53bzrhpg6nine\r\n" + //
                "t3sxccdtzvhvfive\r\n" + //
                "7762\r\n" + //
                "7gxvmb\r\n" + //
                "644eight5448two\r\n" + //
                "8hxnqrqknththree3\r\n" + //
                "3sevenfive9six\r\n" + //
                "fiveseven3threemkppbkpxhqgn\r\n" + //
                "czseven6418mqkjdlftcjfbjsd4\r\n" + //
                "971ponenckqqv1\r\n" + //
                "ninesevenmqqtcnl151seven2\r\n" + //
                "7cmrgqbzfour\r\n" + //
                "3six6fourdxbxngjonelzhjl\r\n" + //
                "txtfxpsmmlninefour8q8\r\n" + //
                "pqhpzfive3four\r\n" + //
                "7bggjsjrsv\r\n" + //
                "49ninefive1fivenstnfcm5\r\n" + //
                "seven2lrkhzgkj5fourtwo\r\n" + //
                "eightone7717eight9\r\n" + //
                "fld3threetwo1three\r\n" + //
                "1fourfive34onetszfour\r\n" + //
                "mxfdscrkbr8nine53seven\r\n" + //
                "onethree4fivemxlchhzqbzpvszj7\r\n" + //
                "cjzhpqseven1fivetwofour78\r\n" + //
                "9vsnhq22ksrrjmkhvdtwo\r\n" + //
                "2lzkxtvseventhreeseventwo\r\n" + //
                "three8fourfivetwozgcrbrxdjk\r\n" + //
                "87vqrqfvxrkdsix3\r\n" + //
                "two3ccsix\r\n" + //
                "spjtwo5four\r\n" + //
                "53gvzvzrnr29mrxljz\r\n" + //
                "onefourone1ninethreeeight66\r\n" + //
                "6kbt\r\n" + //
                "3nc5eight\r\n" + //
                "sevennkbjttdjv216m9djcrntqxx\r\n" + //
                "jzs333tjlhhroneklmmhflgvb\r\n" + //
                "two9seven2eight834five\r\n" + //
                "fivetwo4two3five\r\n" + //
                "five76\r\n" + //
                "9sevenljjrrrrvfg\r\n" + //
                "tlttwonermnfrl94\r\n" + //
                "xpbjpfzbkcgseven36fiveseven\r\n" + //
                "7fivefourhvjf6seven\r\n" + //
                "5three765nkj\r\n" + //
                "eight8nine8eighttwonine3\r\n" + //
                "2fivesixvfhninehbsfklrhgzfourjdjgb\r\n" + //
                "cdthree6vbntwo9\r\n" + //
                "sevenfpnmvftmpn8\r\n" + //
                "qcbhgzqtrbcc6\r\n" + //
                "ntvtxbdkcvtxdkzdz5kvkvdbxhdj5twojxfivekxvdtmg\r\n" + //
                "pzlxrnsqlfour9hdpllf9sxjtxntwo\r\n" + //
                "7prlzzkninenxthqdk4nine\r\n" + //
                "twothhhbfourbsdbmsixczrhddqdt1\r\n" + //
                "nineninefivetwo6eightfour74\r\n" + //
                "foureightghgrjtwo5zvnrxttwo4\r\n" + //
                "two8five\r\n" + //
                "hltjz5two1seven19\r\n" + //
                "sixcfz1jpfp3onesix57\r\n" + //
                "544\r\n" + //
                "7626\r\n" + //
                "fhzhpfivebbkvsix71\r\n" + //
                "xtwonefive1eight7cfss18\r\n" + //
                "threeninefmlbfznine6sixtwohfxnfffive\r\n" + //
                "szpgrtwo7\r\n" + //
                "3xsixtwo1nzlpb\r\n" + //
                "5three1rhcczoneg\r\n" + //
                "onefourz3tff6htmmqk\r\n" + //
                "mfclgcvn8fourkxjdtwohsxphnftsn\r\n" + //
                "392one29\r\n" + //
                "2hpflkrtwo\r\n" + //
                "8ncfncgvtcgxd3rkfqb3twodlldrzqsix\r\n" + //
                "3three63eighttwovgsdkx18\r\n" + //
                "6sixfour\r\n" + //
                "zksq2xdxkz1onebtbmbmmlc71vldqsk\r\n" + //
                "r2\r\n" + //
                "1ncdcsbq\r\n" + //
                "8cbdqgbcc1six5pxdbkgzjhq\r\n" + //
                "tltwopsjsgtvvftc2six\r\n" + //
                "fournvseight3two3\r\n" + //
                "four57cphtrbghtscdhkhjttr\r\n" + //
                "qninesixtrrjxgbvms9five28six\r\n" + //
                "one8qsixthree75csc\r\n" + //
                "8pqd4threefivephpkqcgnine\r\n" + //
                "nkfjpxqhsjmbbx64rpdfqksmfq877\r\n" + //
                "677sixbgg1\r\n" + //
                "4six3mzzrgcrms5six\r\n" + //
                "gzcmlrqvktstnjmrzqx36pmftnbvr5\r\n" + //
                "honemvzkfbkvxsjnlkhfrs6seven3six\r\n" + //
                "8onemmcjp\r\n" + //
                "sixseventhree8threetwo3six\r\n" + //
                "7sevengdjqlx12three\r\n" + //
                "chgvllfqlfninetwo7twotkntcpls6four\r\n" + //
                "6lvxcqzcfmg9mcjjlnbr9\r\n" + //
                "onelfjdbnntlvndktceight42\r\n" + //
                "95rfdnllb3pqtnpmgbtssbbx\r\n" + //
                "sixkntcqsnmg3eightldfkeight8six\r\n" + //
                "vonexcchsdssblsqd8dsmggkzjsdfclmbpthree7\r\n" + //
                "4msevenfivesevenljxtkxhdfbnine\r\n" + //
                "fksf6\r\n" + //
                "lmmqndlfthree17397\r\n" + //
                "fourninemrr8cljkkqbseven\r\n" + //
                "336six4blbbpxcbdd\r\n" + //
                "ninetwo1threefggtvbrsczftcrthkcmxhtseven\r\n" + //
                "sevensixone4three2\r\n" + //
                "one4four\r\n" + //
                "bc2\r\n" + //
                "qhgndzxpdmonecbjqtwojvkftdlfvnhqrtpdb4lbkgffvlp\r\n" + //
                "324fiveninenzp\r\n" + //
                "c54\r\n" + //
                "482799\r\n" + //
                "6ninemd\r\n" + //
                "kd3ljjxmmckrcbrcshxflgs6llvvthrhvd2\r\n" + //
                "hjlxsksix2eight\r\n" + //
                "one12twotzchrdfpg\r\n" + //
                "3dfksprqsvzmr2eight4\r\n" + //
                "sftsktwofjxbhhvseven76sevengtptwonej\r\n" + //
                "seven2threefour4two\r\n" + //
                "2tdzxcbnpnx4\r\n" + //
                "2b6six4lsglzkbjxk2\r\n" + //
                "kfrntpdnl6sixvs3lxcrpjmkkff\r\n" + //
                "ninesix8xkhmmnplggvng\r\n" + //
                "3jjd5onevssix\r\n" + //
                "nine2cfbhdmgptwo4xz8\r\n" + //
                "sdjtzbzm1threethreedhvhshgvnn3\r\n" + //
                "sevenone534bgjmzlpcmxfz\r\n" + //
                "pvvbcnlq8djdp21lhdgkfkleightoneightlxv\r\n" + //
                "4xgjzmcbkn2jgb41\r\n" + //
                "4pmfbgqrjdrkmxfjthreeone2\r\n" + //
                "eight7ninefqxjvm3oneightx\r\n" + //
                "1ntbgttnbfive8\r\n" + //
                "6nqfive\r\n" + //
                "fourpdxvg1dqhtbc\r\n" + //
                "8ninemrdtwo\r\n" + //
                "8onesbdp\r\n" + //
                "34kxkvvdkfourmktjbzqpktwo5\r\n" + //
                "8jjnjvzrzkmkj8qqsevenfjkqnbvlrqdnbfnxvb\r\n" + //
                "ljhpqnqfdkstssrptpq1hhv\r\n" + //
                "dsix7df4qhsvjp53vlnhthp\r\n" + //
                "fourpq9\r\n" + //
                "dcvlmlvbtwo5jlfkhmxxrldsqqhkztx1sevenfive\r\n" + //
                "1rgnhdjrcvhnxhk5ndfxprfmmgff\r\n" + //
                "8jhqfm3bonen7\r\n" + //
                "2eight2km7kjdkltnfivesixnine\r\n" + //
                "8j5onecmbceightoneseven\r\n" + //
                "nvvskqrjfz77four21tvclspzgjq8\r\n" + //
                "fhdlvm52seven5ninethclsbhbmcsixtx\r\n" + //
                "8btlvsfpz\r\n" + //
                "sevenonepsxfdhqck5fzvftnsix\r\n" + //
                "five4twoone56\r\n" + //
                "rzgxzdzqrmseven1rrkpbp\r\n" + //
                "vvhpzfcbchtwo3seven8nine3\r\n" + //
                "three7zqxvhmbnrsdxvnpjsevenninefour2\r\n" + //
                "6fivesblnqfjtrninekrxvzd927\r\n" + //
                "sixfp2xfdqqkblc9\r\n" + //
                "nlvxkslrgjrsfive2\r\n" + //
                "kvxtdkfvxntwo7hvqlzz\r\n" + //
                "3five4twolvxnmzltcbthree\r\n" + //
                "2sevenfive6\r\n" + //
                "sixseven3113ncgzrjjkr\r\n" + //
                "2gppmh39dmmgjks\r\n" + //
                "363czlhjeight95\r\n" + //
                "zk1sixsix6twosix\r\n" + //
                "8fourtc5\r\n" + //
                "sixeight1three2twonine87\r\n" + //
                "5vvnh\r\n" + //
                "fhnvvkhsx3\r\n" + //
                "one9nine\r\n" + //
                "jnrk8r\r\n" + //
                "zhjqc66oneightxf\r\n" + //
                "three72cpzhp2pmgzkddb8\r\n" + //
                "6sixtcxqcv\r\n" + //
                "three3mdqgkhjdbc1nine76nvht\r\n" + //
                "dqbk6fourfssthlnjmgmjfjf72\r\n" + //
                "fjgjfbv2dlmqgtssnmonesevenfoureighttwo\r\n" + //
                "66gqffpzqfs\r\n" + //
                "zpmslbnm75foureightspkjssseventwo\r\n" + //
                "81xjd3\r\n" + //
                "t2three7zqcnklffivefive\r\n" + //
                "kfdkflvrgkfour6threevhdm\r\n" + //
                "gpjdrtm2sbttvbcxdvfmc3one5three\r\n" + //
                "xcpjgnninenineonenine3fourfourqghsvqfn\r\n" + //
                "hvxtnvtn9twot\r\n" + //
                "svftdtjhlone5twosevenonekjxtnnnrg5\r\n" + //
                "2ninesixthree\r\n" + //
                "88twofourf\r\n" + //
                "14brpnzhmlljgxxc\r\n" + //
                "rzzmsskzbsonelts28\r\n" + //
                "34ninerft5\r\n" + //
                "rzvlkjvone142oneightpv\r\n" + //
                "onenzeightvcgzhpkmfn3rxninenstzzbv\r\n" + //
                "78xtwo3qmjvnlmvslqftd\r\n" + //
                "twoeightnine4ctzmjrfjtqpv8g4\r\n" + //
                "9pcfive7four7nine\r\n" + //
                "7kjnfhncjxcdhmsptr9srht9\r\n" + //
                "89548szcgrnvfive\r\n" + //
                "xdtgbmkknmoneseven6jtzmlbpcktncfcllvfgckqbpxtwo\r\n" + //
                "nfjqcnine68eight\r\n" + //
                "61fqhc\r\n" + //
                "bljszntg1hchhb\r\n" + //
                "eight331qs5drzfn\r\n" + //
                "75733\r\n" + //
                "sevenfour7fourfive3\r\n" + //
                "qhn7jrcxzxm\r\n" + //
                "72fournpppvgzxhfkz15pbcvhlqm\r\n" + //
                "kzktsfzq5dhhmzfbx55\r\n" + //
                "sjcqgjnxrcxhnineninemzpmczrxbppp5\r\n" + //
                "three8dqhstsgpc78\r\n" + //
                "g46zlqxtn4\r\n" + //
                "fivegzddrsevenseven9xmztgpjprxseven3\r\n" + //
                "9nqdflnboneeightnineone2\r\n" + //
                "3hxlf8nine9\r\n" + //
                "6sx9eight4\r\n" + //
                "77two121\r\n" + //
                "two31ltrbfrsix1\r\n" + //
                "sevenone575jxgcvqjzcrthktczhqnq1\r\n" + //
                "53phstwo\r\n" + //
                "5sixkgmvkxcf\r\n" + //
                "3mlcvx\r\n" + //
                "164vpmdfeightzqsddcd\r\n" + //
                "55jcqcfthtgsssbc\r\n" + //
                "kmfsxjv4mrpvceight857zdqtqb6\r\n" + //
                "bdms1czcpxgcgb1jsjhpzncxdrqcbhkfivexgzlq\r\n" + //
                "ninenineeightfivedhthreelfour5\r\n" + //
                "mbsmkshmsbnxbflmrz7qzqz87qqqxbhphgbvgseven\r\n" + //
                "9sevenldstrnjtkdkjtlspsjmzzttzdzsix\r\n" + //
                "5lsrdqxghnl1\r\n" + //
                "64twoninethreeqqfrzcmmrfqnbp\r\n" + //
                "khoneightsevenrflbbdmfourm6nhfdxzpkhlbsdqgvtctlp\r\n" + //
                "eighteightfive5\r\n" + //
                "eightrfourrbscmnrsxg9kjj\r\n" + //
                "ninexpbbmlsevenfour9\r\n" + //
                "ntnckzcfour9twosrff\r\n" + //
                "rnxdgvfivesix1psstntffn\r\n" + //
                "cbcxxst47three2ninevkpbcspcj\r\n" + //
                "16seven5qbpnhqxrcjvtwo\r\n" + //
                "849two8185\r\n" + //
                "seven2seven2one8fourfourseven\r\n" + //
                "fourdjjmtvfbr12\r\n" + //
                "sevennvrfqzl9lhgsflkk\r\n" + //
                "cdhklbhntwosgbpqmljhsevensfff1onesixvmdxcglt\r\n" + //
                "6pcqhlzzzone\r\n" + //
                "eightqkthfivesevenfpxbrnkphfttgstdv3\r\n" + //
                "48fivesevenfivetwo\r\n" + //
                "n5fivefour\r\n" + //
                "4gnnbznfour\r\n" + //
                "1threefivebcgxzpd\r\n" + //
                "ttmeightwo19mrnhbgxz2gjdctxvhtzpkq\r\n" + //
                "sevenmtlmpzlzgzq5one29\r\n" + //
                "314threehdmtckfgtxbvdg\r\n" + //
                "1fivefour4jninevgdxthreeone\r\n" + //
                "bhkjl84fiveeight\r\n" + //
                "sgtbgcrplgfqqqkkxsveightseven2\r\n" + //
                "twonine9\r\n" + //
                "3nineqffxrtthree98spldqjdrqzzcs\r\n" + //
                "one9fpgbcdsldpfour\r\n" + //
                "6two1sevenmrxbvkp22\r\n" + //
                "ctdsninethree5\r\n" + //
                "cszlntkkq4prfcrdsx4\r\n" + //
                "cmvxcgtgrsbjsd8189\r\n" + //
                "4sixrshzpspnzvftftwotk8bmcrpn\r\n" + //
                "four5pbqqpdgcmkspsccmgffive939\r\n" + //
                "j3eight2\r\n" + //
                "6twosixeightfkfftzthree\r\n" + //
                "hhjn7ccfxjl3eight\r\n" + //
                "2fiveseven\r\n" + //
                "four9rt\r\n" + //
                "7ffflzh5zrqftwonehht\r\n" + //
                "4qfive\r\n" + //
                "four7h\r\n" + //
                "six8four149six8\r\n" + //
                "nine74six1hblnnrone\r\n" + //
                "sixtlrmmckxgsmskqdmtnvvmncmdtqtmpfive4\r\n" + //
                "5seven95bmrtd\r\n" + //
                "17cgstgbcjsixvlzkqh3fgsvmcssjvsevenffrjtt\r\n" + //
                "6576bkmbjplfive7seven9\r\n" + //
                "nrbmhmkbxdntb17qbncrtmvjcsix4\r\n" + //
                "8dckvflvm\r\n" + //
                "33seven7nmjlctwovrpjpvmrgr\r\n" + //
                "2eighttwo7mdv9\r\n" + //
                "vk9gone\r\n" + //
                "9cdxlcxgvoneseveneight\r\n" + //
                "8five7one\r\n" + //
                "sevendtslgtkcrs1rqpkl4mq5five8\r\n" + //
                "3thhhqplbqczvkg67\r\n" + //
                "7661dqjcnsix7knccb\r\n" + //
                "four3eightbslcfbsbvj4\r\n" + //
                "2fivegfvhsvsj4fourqxd\r\n" + //
                "six35smmsqtnmtwo3threeeighttwo\r\n" + //
                "9fchjtgvfvpxlvpbghn\r\n" + //
                "threefoureighttwo1q\r\n" + //
                "fiveeighttwo6\r\n" + //
                "25three9eighteightsix\r\n" + //
                "cjhbnineone342xjvfour\r\n" + //
                "sixnine3\r\n" + //
                "1nine53\r\n" + //
                "5fouronevzstmptgrgffrprbbjnrhfzmfour\r\n" + //
                "fnlvqxgbseven3qdbsvqcm8sixthreerfp\r\n" + //
                "foureighteight2\r\n" + //
                "foureight82dx8gdqzrpssd4jqkzm\r\n" + //
                "dpthree2565cqgthree4\r\n" + //
                "cjjjkftntjq4\r\n" + //
                "1qdmmfivetwo\r\n" + //
                "lb4four\r\n" + //
                "two6hjgqt\r\n" + //
                "ddjchjglpbcsfourdtvtcbzb3five\r\n" + //
                "6twojqffjcbxone\r\n" + //
                "4gc6cskjfptjxbpone\r\n" + //
                "32gfttjsdtfvsixone\r\n" + //
                "oneffjrrtrx4xlscjrpcdzv\r\n" + //
                "hznvzf59jfsftctzh1343\r\n" + //
                "pkxpqnbvgscseventhreeeight2two3\r\n" + //
                "tgsrfcseight5four\r\n" + //
                "9three5\r\n" + //
                "njddsqsix5three\r\n" + //
                "drpksbtwo6jgxmphdnvjbxc951\r\n" + //
                "dltwone554rrczft9four\r\n" + //
                "ninethreeghlldqbtl69bvpbmxx\r\n" + //
                "four6spcfqgvvcvz6ninedtltbcnhsj\r\n" + //
                "7lfnzntzjxvthreeonefourthreevssnvvgzc\r\n" + //
                "3fourxxqbfdjxjdmrbxxzgxjhmvxh\r\n" + //
                "pkxjxrszx4\r\n" + //
                "onetwoqpzltxj4threetwokzlcqrvmpq\r\n" + //
                "mpfslkxeighttdfcbpvdjbfb84hsbz\r\n" + //
                "twosixeight72gdvmqbnpq\r\n" + //
                "threefivenndkfive4lqhkxqfthree\r\n" + //
                "92cpsgjonefivethreefourvnqmrn\r\n" + //
                "8eightbtcskqbl\r\n" + //
                "8eightqcqcfrtdc8sixtwomfdg\r\n" + //
                "5z14\r\n" + //
                "7sevenfiveonefbsgzzf5ninevjhqx\r\n" + //
                "57eighttcspqjtxponeightffd\r\n" + //
                "5ninenxthreeonectxfqmrlskzkxclghth\r\n" + //
                "97ttkhsvqfivez6\r\n" + //
                "lvkkp9jkkxrmph1\r\n" + //
                "jfnfpzqttgzmcrhn3nvbddtnrtxfoursix\r\n" + //
                "7ff7tgdzfour\r\n" + //
                "3four8kggghfzmcq1\r\n" + //
                "onefour4xfnpgfrfp\r\n" + //
                "43pbxbjp6vqvrvkvc\r\n" + //
                "twofournkcj56nine5\r\n" + //
                "one9qzkptjmeight\r\n" + //
                "f86ninen24twothree\r\n" + //
                "three2ffqzzzzbdm837qtczrbpd\r\n" + //
                "6five49\r\n" + //
                "399ffk\r\n" + //
                "825pbghkzmz\r\n" + //
                "27eighteight38sixfive\r\n" + //
                "2fivepqqcnphkfc19xnqfljkrqt\r\n" + //
                "769clhcfmcbnntlrrtg21\r\n" + //
                "323jmphjone\r\n" + //
                "lpgvnlqtwo8\r\n" + //
                "97onesix5\r\n" + //
                "99dccchbdfdlczdfxtfbh4\r\n" + //
                "8tkqfsdsevenfour11\r\n" + //
                "4klm3fiveeightcszvlftm1\r\n" + //
                "eight6foureightfouronefht6\r\n" + //
                "qpfive1\r\n" + //
                "32nrjhnnldb\r\n" + //
                "7ninefourhpbfivermgkkxqsixnjkrntfv\r\n" + //
                "9mzjsevenghctqjcbjz\r\n" + //
                "two95gdfive\r\n" + //
                "5flpvgjsmbbxgsgh2threesqjnoneightdt\r\n" + //
                "mtpcvjlq2891rnine8\r\n" + //
                "srhrgtwonine4\r\n" + //
                "fivesixninenkkrnpthreeseven6mffive\r\n" + //
                "qrmtfour8\r\n" + //
                "eightfourfive4\r\n" + //
                "558\r\n" + //
                "15sixbfdsgrdmponefour\r\n" + //
                "5threepfqbrkcgrv\r\n" + //
                "twolxzdhfourqjeightfour55zjvconeightnf\r\n" + //
                "hmscktxrthreeqrp26\r\n" + //
                "27kzbhxzfiverrzkdrxqfd3two\r\n" + //
                "765eight748vzflchf\r\n" + //
                "6fourljfoursix3\r\n" + //
                "nineone9\r\n" + //
                "dtwone672fiveqzzcfrpzfjmhttninetgm\r\n" + //
                "clkseveneight8jcgmtmkrv\r\n" + //
                "fourfive4vqtqtngssone\r\n" + //
                "rkjjcbgsxfzxjfd2hjonerqkkhnxpboneh\r\n" + //
                "one3mbccxfv7rgtxbnvs7\r\n" + //
                "61pxsixpztmvfr5eight4ntgl\r\n" + //
                "63kmhbdgdbnbctkrtwotmd4tx\r\n" + //
                "fiveseven4eightwolq\r\n" + //
                "4three2fivecnlzgone3\r\n" + //
                "7mmmfrrdcqs\r\n" + //
                "fivegfk5sixeight7pt14\r\n" + //
                "19two\r\n" + //
                "1gqsqnmbvlzklsxdbmeight1six4fourgztmkqsl\r\n" + //
                "sevenzbqdzlmthree7two381eight\r\n" + //
                "eight7nxzvrpxl\r\n" + //
                "fourtwothreeqjvqgsbtlmgqnb9sevenrxn\r\n" + //
                "5eight4sixeightbggshzhjtwo2dsvhtsgg\r\n" + //
                "3oneeightrhzktblfcp5\r\n" + //
                "339bfrsfdbbxv32zxjxkflknlvsq\r\n" + //
                "51\r\n" + //
                "34eightcvgm\r\n" + //
                "gb944hzjhdtdcg9\r\n" + //
                "seven2khjt\r\n" + //
                "sixpgsvqxdgd8813rrzv\r\n" + //
                "six1eightrksvzhltnnfivefqvnxcsjzzthree1\r\n" + //
                "89xz\r\n" + //
                "jxzccq8eighteight\r\n" + //
                "rn4ncmgllzht\r\n" + //
                "nhrptztv2eightseven\r\n" + //
                "sixbztt3sevenjnhzxkgsbsvmq\r\n" + //
                "eightsixeight9two5four\r\n" + //
                "5kgkrnbplph7\r\n" + //
                "fivefour3one37sevenbhd\r\n" + //
                "one6onepkpnfhqmp\r\n" + //
                "1sevenqzcgsnine1zkone\r\n" + //
                "1vbbppvtxonefive\r\n" + //
                "vpxlbcqfivejhxh69six14six\r\n" + //
                "54kzqzvfshddq\r\n" + //
                "zk124jcgnc3three1\r\n" + //
                "fbkvqqbhmkfiveone9kctfour7\r\n" + //
                "jkzgeightfour7nine6\r\n" + //
                "cdvxvmtwofourgbsk9kmfrtv\r\n" + //
                "x9one\r\n" + //
                "gsixfourzkmnmvk41djssgh\r\n" + //
                "threehvpdzlhnzpthree9\r\n" + //
                "2z\r\n" + //
                "vttbsmn1seven9nine4\r\n" + //
                "xtht483fivet\r\n" + //
                "threehgxlkzrd1\r\n" + //
                "sevensixmb68sixthreefive1\r\n" + //
                "5sfqxpx2fiveone\r\n" + //
                "38zdpcljqkf\r\n" + //
                "two32ndxvvqpnn5\r\n" + //
                "1fourprmkdzqxqsonedlkhxbqplx\r\n" + //
                "3nine5two8three\r\n" + //
                "4sbvcnsjdmktwofourseven\r\n" + //
                "moneeight2jjrfvfxztcseven\r\n" + //
                "two8three3twoljpzzshzgfqjpb\r\n" + //
                "twosix7nineseven\r\n" + //
                "seight3qvmq2f1kkfone\r\n" + //
                "xtwonezkxhsdkqvmp2fmcmqxcczpeight\r\n" + //
                "5sixthree22fourfoursix\r\n" + //
                "fivezqpspcbzkdmmtwo3ssgpfgkhnrpplt\r\n" + //
                "lbtsdpgjp73\r\n" + //
                "3rccfnineffpgrmh\r\n" + //
                "5bsnjxljdcsixtwo53\r\n" + //
                "fivefour4fourg9\r\n" + //
                "98seven\r\n" + //
                "sevenninemskq8\r\n" + //
                "dhpbgtkmjfourone6rsgnpvsbjtkfqsvrs9threethree\r\n" + //
                "one5nine\r\n" + //
                "ninelnsmgk3seven27eightsshhpqpb\r\n" + //
                "fourtwoqscffdv4nmvngxbqht\r\n" + //
                "ndtvfive2brkzntrjjl179\r\n" + //
                "8six82one\r\n" + //
                "nine5fivecgfsbvbtsn57five7djxlclnfv\r\n" + //
                "2gzqrfldtlpeight3fivencmlmffivevqkhncfm\r\n" + //
                "7bbfbcvh6\r\n" + //
                "ffnrprtnine1tjznmckv5sixczv";
}
