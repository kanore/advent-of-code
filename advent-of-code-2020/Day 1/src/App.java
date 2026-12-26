import java.util.HashSet;
import java.util.Set;

public class App {
    public static void main(String[] args) throws Exception {

        //1
        Set<Integer> set = new HashSet<>();
        for (String s : input.split("\r\n")) {

            if (set.contains(2020 - Integer.valueOf(s))) {
                System.out.println("Valor: " + (Integer.valueOf(s) * (2020-Integer.valueOf(s))));
                break;
            } else {
                set.add(Integer.valueOf(s));
            }
        }

        //2
        boolean founded = false;
        String[] strings = input.split("\\r\\n");
        for (int i = 0; i < strings.length && !founded; i++) {
            for (int j = i + 1; j < strings.length && !founded; j++) {
                int tmp = Integer.valueOf(strings[i]) + Integer.valueOf(strings[j]);
                if (tmp < 2020) {
                    for (int k = j + 1; k < strings.length && !founded; k++) {
                    System.out.println("ite: " + Integer.valueOf(strings[i]) +"-"+ Integer.valueOf(strings[j]) +"-"+ Integer.valueOf(strings[k]));
                        if ((2020 - tmp) == Integer.valueOf(strings[k])) {
                            founded = true;
                            System.out.println("Found 3: " + (Integer.valueOf(strings[i]) * Integer.valueOf(strings[j]) * Integer.valueOf(strings[k])));
                        }
                    }
                }
                
            }
        }
    }

    static String input = "1337\r\n" + //
                "1906\r\n" + //
                "2007\r\n" + //
                "1939\r\n" + //
                "818\r\n" + //
                "1556\r\n" + //
                "2005\r\n" + //
                "1722\r\n" + //
                "1484\r\n" + //
                "1381\r\n" + //
                "1682\r\n" + //
                "1253\r\n" + //
                "1967\r\n" + //
                "1718\r\n" + //
                "2002\r\n" + //
                "1398\r\n" + //
                "1439\r\n" + //
                "1689\r\n" + //
                "1746\r\n" + //
                "1979\r\n" + //
                "1985\r\n" + //
                "1387\r\n" + //
                "1509\r\n" + //
                "1566\r\n" + //
                "1276\r\n" + //
                "1625\r\n" + //
                "1853\r\n" + //
                "882\r\n" + //
                "1750\r\n" + //
                "1390\r\n" + //
                "1731\r\n" + //
                "1555\r\n" + //
                "1860\r\n" + //
                "1675\r\n" + //
                "1457\r\n" + //
                "1554\r\n" + //
                "1506\r\n" + //
                "1639\r\n" + //
                "1543\r\n" + //
                "1849\r\n" + //
                "1062\r\n" + //
                "1869\r\n" + //
                "1769\r\n" + //
                "1858\r\n" + //
                "1916\r\n" + //
                "1504\r\n" + //
                "1747\r\n" + //
                "1925\r\n" + //
                "1275\r\n" + //
                "1273\r\n" + //
                "1383\r\n" + //
                "1816\r\n" + //
                "1814\r\n" + //
                "1481\r\n" + //
                "1649\r\n" + //
                "1993\r\n" + //
                "1759\r\n" + //
                "1949\r\n" + //
                "1499\r\n" + //
                "1374\r\n" + //
                "1613\r\n" + //
                "1424\r\n" + //
                "783\r\n" + //
                "1765\r\n" + //
                "1576\r\n" + //
                "1933\r\n" + //
                "1270\r\n" + //
                "1844\r\n" + //
                "1856\r\n" + //
                "1634\r\n" + //
                "1261\r\n" + //
                "1293\r\n" + //
                "1741\r\n" + //
                "668\r\n" + //
                "1573\r\n" + //
                "1599\r\n" + //
                "1877\r\n" + //
                "1474\r\n" + //
                "1918\r\n" + //
                "476\r\n" + //
                "1515\r\n" + //
                "1029\r\n" + //
                "202\r\n" + //
                "1589\r\n" + //
                "1867\r\n" + //
                "1503\r\n" + //
                "1582\r\n" + //
                "1605\r\n" + //
                "1557\r\n" + //
                "587\r\n" + //
                "1462\r\n" + //
                "1955\r\n" + //
                "1806\r\n" + //
                "1834\r\n" + //
                "1739\r\n" + //
                "1343\r\n" + //
                "1594\r\n" + //
                "1622\r\n" + //
                "1972\r\n" + //
                "1527\r\n" + //
                "1798\r\n" + //
                "1719\r\n" + //
                "1866\r\n" + //
                "134\r\n" + //
                "2000\r\n" + //
                "1992\r\n" + //
                "1966\r\n" + //
                "1909\r\n" + //
                "1340\r\n" + //
                "1621\r\n" + //
                "1921\r\n" + //
                "1256\r\n" + //
                "1365\r\n" + //
                "1314\r\n" + //
                "1748\r\n" + //
                "1963\r\n" + //
                "1379\r\n" + //
                "1627\r\n" + //
                "1848\r\n" + //
                "1977\r\n" + //
                "1917\r\n" + //
                "1826\r\n" + //
                "1716\r\n" + //
                "1631\r\n" + //
                "1404\r\n" + //
                "1936\r\n" + //
                "1677\r\n" + //
                "1661\r\n" + //
                "1986\r\n" + //
                "1997\r\n" + //
                "1603\r\n" + //
                "1932\r\n" + //
                "1780\r\n" + //
                "1902\r\n" + //
                "2009\r\n" + //
                "1257\r\n" + //
                "1871\r\n" + //
                "1362\r\n" + //
                "1662\r\n" + //
                "1507\r\n" + //
                "1255\r\n" + //
                "1539\r\n" + //
                "1962\r\n" + //
                "1886\r\n" + //
                "1513\r\n" + //
                "1264\r\n" + //
                "1873\r\n" + //
                "1700\r\n" + //
                "807\r\n" + //
                "1426\r\n" + //
                "1697\r\n" + //
                "1698\r\n" + //
                "1519\r\n" + //
                "1791\r\n" + //
                "1240\r\n" + //
                "1542\r\n" + //
                "1497\r\n" + //
                "1761\r\n" + //
                "1640\r\n" + //
                "1502\r\n" + //
                "1770\r\n" + //
                "1437\r\n" + //
                "1333\r\n" + //
                "1805\r\n" + //
                "1591\r\n" + //
                "1644\r\n" + //
                "1420\r\n" + //
                "1809\r\n" + //
                "1587\r\n" + //
                "1421\r\n" + //
                "1540\r\n" + //
                "1942\r\n" + //
                "470\r\n" + //
                "1940\r\n" + //
                "1831\r\n" + //
                "1247\r\n" + //
                "1632\r\n" + //
                "1975\r\n" + //
                "1774\r\n" + //
                "1919\r\n" + //
                "1829\r\n" + //
                "1944\r\n" + //
                "1553\r\n" + //
                "1361\r\n" + //
                "1483\r\n" + //
                "1995\r\n" + //
                "1868\r\n" + //
                "1601\r\n" + //
                "1552\r\n" + //
                "1854\r\n" + //
                "1490\r\n" + //
                "1855\r\n" + //
                "1987\r\n" + //
                "1538\r\n" + //
                "1389\r\n" + //
                "1454\r\n" + //
                "1427\r\n" + //
                "1686\r\n" + //
                "1456\r\n" + //
                "1974";
}
