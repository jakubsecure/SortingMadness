package pl.put.poznan.sorting.logic.Utils;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pl.put.poznan.sorting.logic.Algorithms.Sorters;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AlgorithmSelectionTest {

    // short data no limit
    @ParameterizedTest( name = "Expected algorithm = {2} ")
    @MethodSource("numbersShortNoLimitData")
    public void numbersShortNoLimit(long[] numbers, String order, Sorters expected) {
        SortingMechanism sm = new SortingMechanism(numbers, order, null);
        AlgorithmSelection as = new AlgorithmSelection(sm);

        Sorters selectedSorter = as.selectAlgorithm();

        assertEquals(expected, selectedSorter);
    }

    @ParameterizedTest( name = "Expected algorithm = {2} ")
    @MethodSource("stringsShortNoLimitData")
    public void stringShortNoLimit(String[] values, String order, Sorters expected) {
        SortingMechanism sm = new SortingMechanism(values, order, null);
        AlgorithmSelection as = new AlgorithmSelection(sm);

        Sorters selectedSorter = as.selectAlgorithm();

        assertEquals(expected, selectedSorter);
    }

    @ParameterizedTest( name = "Expected algorithm = {2} ")
    @MethodSource("numbers2dShortNoLimitData")
    public void numbers2dShortNoLimit(long[][] values, String order, int index, Sorters expected) {
        SortingMechanism sm = new SortingMechanism(values, order, index, null);
        AlgorithmSelection as = new AlgorithmSelection(sm);

        Sorters selectedSorter = as.selectAlgorithm();

        assertEquals(expected, selectedSorter);
    }

    @ParameterizedTest( name = "Expected algorithm = {2} ")
    @MethodSource("strings2dShortNoLimitData")
    public void strings2dShortNoLimit(String[][] values, String order, int index, Sorters expected) {
        SortingMechanism sm = new SortingMechanism(values, order, index, null);
        AlgorithmSelection as = new AlgorithmSelection(sm);

        Sorters selectedSorter = as.selectAlgorithm();

        assertEquals(expected, selectedSorter);
    }



    // nearly sorted data
    @ParameterizedTest( name = "Expected algorithm = {2} ")
    @MethodSource("numbersNearlySortedNoLimitData")
    public void numbersNearlySorted(long[] values, String order, Sorters expected) {
        SortingMechanism sm = new SortingMechanism(values, order, null);
        AlgorithmSelection as = new AlgorithmSelection(sm);

        Sorters selectedSorter = as.selectAlgorithm();

        assertEquals(expected, selectedSorter);
    }

    @ParameterizedTest( name = "Expected algorithm = {2} ")
    @MethodSource("stringsNearlySortedNoLimitData")
    public void stringsNearlySorted(String[] values, String order, Sorters expected) {
        SortingMechanism sm = new SortingMechanism(values, order, null);
        AlgorithmSelection as = new AlgorithmSelection(sm);

        Sorters selectedSorter = as.selectAlgorithm();

        assertEquals(expected, selectedSorter);
    }

    @ParameterizedTest( name = "Expected algorithm = {2} ")
    @MethodSource("numbers2dNearlySortedNoLimitData")
    public void numbers2dNearlySorted(long[][] values, String order, int index, Sorters expected) {
        SortingMechanism sm = new SortingMechanism(values, order, index, null);
        AlgorithmSelection as = new AlgorithmSelection(sm);

        Sorters selectedSorter = as.selectAlgorithm();

        assertEquals(expected, selectedSorter);
    }

    @ParameterizedTest( name = "Expected algorithm = {2} ")
    @MethodSource("strings2dNearlySortedNoLimitData")
    public void strings2dNearlySorted(String[][] values, String order, int index, Sorters expected) {
        SortingMechanism sm = new SortingMechanism(values, order, index, null);
        AlgorithmSelection as = new AlgorithmSelection(sm);

        Sorters selectedSorter = as.selectAlgorithm();

        assertEquals(expected, selectedSorter);
    }


    // random data, low limit
    @ParameterizedTest( name = "Expected algorithm = {2} ")
    @MethodSource("numbersRandomLowLimit")
    public void numbersRandomLowLimit(long[] values, String order, Sorters expected) {
        SortingMechanism sm = new SortingMechanism(values, order,20);
        AlgorithmSelection as = new AlgorithmSelection(sm);

        Sorters selectedSorter = as.selectAlgorithm();

        assertEquals(expected, selectedSorter);
    }

    @ParameterizedTest( name = "Expected algorithm = {2} ")
    @MethodSource("stringsRandomLowLimit")
    public void stringsRandomLowLimit(String[] values, String order, Sorters expected) {
        SortingMechanism sm = new SortingMechanism(values, order,20);
        AlgorithmSelection as = new AlgorithmSelection(sm);

        Sorters selectedSorter = as.selectAlgorithm();

        assertEquals(expected, selectedSorter);
    }

    @ParameterizedTest( name = "Expected algorithm = {2} ")
    @MethodSource("numbers2dRandomLowLimit")
    public void numbers2dRandomLowLimit(long[][] values, String order, int index, Sorters expected) {
        SortingMechanism sm = new SortingMechanism(values, order, index,20);
        AlgorithmSelection as = new AlgorithmSelection(sm);

        Sorters selectedSorter = as.selectAlgorithm();

        assertEquals(expected, selectedSorter);
    }

    @ParameterizedTest( name = "Expected algorithm = {2} ")
    @MethodSource("strings2dRandomLowLimit")
    public void strings2dRandomLowLimit(String[][] values, String order, int index, Sorters expected) {
        SortingMechanism sm = new SortingMechanism(values, order, index,20);
        AlgorithmSelection as = new AlgorithmSelection(sm);

        Sorters selectedSorter = as.selectAlgorithm();

        assertEquals(expected, selectedSorter);
    }


    // reverse sorted numbers
    @ParameterizedTest( name = "Expected algorithm = {2} ")
    @MethodSource("numbersReverseSorted")
    public void numbersReverseSorted(long[] numbers, String order, Sorters expected) {
        SortingMechanism sm = new SortingMechanism(numbers, order, null);
        AlgorithmSelection as = new AlgorithmSelection(sm);

        Sorters selectedSorter = as.selectAlgorithm();

        assertEquals(expected, selectedSorter);
    }

    private static Stream<Arguments> numbersShortNoLimitData() {
        return Stream.of(
                Arguments.of(
                        new long[]{-23, -1, 47, 24, -49, 32, 42, 38, 34, -22, -15, -2, 46, 0, 27, -22, 45, 7, -37, 1},
                        "asc",
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new long[]{-769, 4567, 4041, 3326, -4306, 693, -2192, -4251, 3162, -4928, -4485, 1982, -2808, 4150, 3710, -4133, -3864, -489, -3187, -926},
                        "asc",
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new long[]{-9,-34,-14,-100,-60,-29, -58, -82, -85, -4, -9, -46, -14, -100, -66, -87, -27, -68, -81, -53},
                        "asc",
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new long[]{111, 175, 101, 116, 94, 90, 164, 93, 141, 182, 33, 68, 130, 82, 117, 69, 71, 15, 8, 155, 194, 67, 41, 153, 151},
                        "asc",
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new long[]{91, 36, 84, 100, 12, 58, 46, 64, 16, 7, 92, 54, 45, 38, 59, 56, 44, 38, 86, 28, 35, 48, 93, 52, 41, 19, 45, 37, 8, 37, 15},
                        "asc",
                        Sorters.QUICK
                )

        );
    }
    private static Stream<Arguments> stringsShortNoLimitData() {
        return Stream.of(
                Arguments.of(
                        new String[]{"kxfq", "m", "zrtplwb", "qnbva", "cjdksfye", "hwo", "pxuizn", "trgv", "elmbk", "sydx", "afjqrwo", "up", "nwzckhtqem", "gbi", "vlypd", "sydx", "ojrnm", "dkw", "bhtxzuq", "fmya"},
                        "asc",
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new String[]{"a7B2k", "Z9xQ", "m3pL8vR1", "K", "w6tY", "9dF4nH", "qR2zT5s", "b8J", "0xP7cV9mL2", "eN4w", "U1gM6", "f5S", "H2jK8r", "y7D0p", "4vB9", "tL3cQ6zW", "n8", "G5mX1", "r2Z4kY", "P9w"},
                        "asc",
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new String[]{"rtxb", "kpzmn", "wq", "hgyfvd", "jlm", "zncbqxk", "tpfw", "bvs", "ndmrkjyt", "x", "rtxb", "qlpzh", "wq", "hgyfvd", "fcsa", "ymtvr", "dkb", "psnwxqjr", "cvz", "gflkthw"},
                        "asc",
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new String[]{"pXr", "ZmKqyL", "b", "TfWnDv", "jHcS", "QvB", "rLkPzMtx", "nG", "dYvJ", "WzXqKtR", "mFp", "sBhCgN", "aE", "KvtYr", "uMjLp", "DqxW", "iZnFbRc", "oTy", "VhSkJmPqX", "gL", "cRwD", "yNpQsB", "HkmT", "eJvWz", "fXrPqLmNtK"},
                        "asc",
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new String[]{"k4z", "m9p2q", "x", "r7w1t5", "b3n", "q8v4", "d2h6f9", "z5", "t1j8c3k", "p6", "w4m", "n7r2x", "f9s", "c3b8", "v5k1z9m", "h2d", "j6p4", "c3b8", "g8t3r1w", "y4", "s9q2n", "l7x", "u3f6", "e5m9b", "a1z4k8r2", "i2v", "f9s", "o6w", "t8h3", "o6w", "k1n7p4q"},
                        "asc",
                        Sorters.MERGE
                )

        );
    }

    private static Stream<Arguments> strings2dShortNoLimitData() {
        return Stream.of(
                Arguments.of(
                        new String[][]{
                                {"kxfq", "bpl", "mrtwzx"},
                                {"m", "qzvkn", "tpa"},
                                {"zrtplwb", "dh", "yckn"},
                                {"qnbva", "sjr", "flxwo"},
                                {"cjdksfye", "g", "uvmpt"},
                                {"hwo", "nxzbkq", "rlt"},
                                {"pxuizn", "vca", "dfjhyw"},
                                {"trgv", "kwm", "bqsxp"},
                                {"elmbk", "jrtz", "np"},
                                {"sydx", "ahf", "ocwvn"},
                                {"afjqrwo", "um", "kltz"},
                                {"up", "bvgx", "hynqdr"},
                                {"nwzckhtqem", "p", "sxdf"},
                                {"gbi", "wlq", "tczkmr"},
                                {"vlypd", "rxj", "mnbs"},
                                {"sydx", "zkg", "pqw"},
                                {"ojrnm", "ctb", "yvfhl"},
                                {"dkw", "qmpzr", "ax"},
                                {"bhtxzuq", "nv", "glk"},
                                {"fmya", "skw", "jrdtpb"}
                        },
                        "asc",
                        1,
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new String[][]{
                                {"a7B2k", "P3m", "x9LwQ"},
                                {"Z9xQ", "v4R", "k2TbN8"},
                                {"m3pL8vR1", "G0", "d6Yn"},
                                {"K", "t7WfJ", "2cZp"},
                                {"w6tY", "B8sK", "n1QrM"},
                                {"9dF4nH", "q", "V5xL2"},
                                {"qR2zT5s", "M3", "h7Wp"},
                                {"b8J", "c4Xn", "T6gK9m"},
                                {"0xP7cV9mL2", "k", "R4wD"},
                                {"eN4w", "H1j", "p6Z8yQ"},
                                {"U1gM6", "z2", "f9BxV"},
                                {"f5S", "W3kL", "d0Nr"},
                                {"H2jK8r", "n", "t5QpM"},
                                {"y7D0p", "C9m", "b3Jw"},
                                {"4vB9", "g5X", "r2T8kN"},
                                {"tL3cQ6zW", "A", "j4Fh"},
                                {"n8", "Y6pV", "m1K3x"},
                                {"G5mX1", "w", "q8C2rD"},
                                {"r2Z4kY", "P7", "s0Lm"},
                                {"P9w", "x3N", "v6F1bJ"}
                        },
                        "asc",
                        2,
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new String[][]{
                                {"rtxb", "kpl", "zmwq"},
                                {"kpzmn", "hv", "dfrt"},
                                {"wq", "njb", "cxlps"},
                                {"hgyfvd", "t", "mbqrk"},
                                {"jlm", "wxcv", "pkn"},
                                {"zncbqxk", "r", "fght"},
                                {"tpfw", "bsm", "qlyzd"},
                                {"bvs", "jkr", "nmfxh"},
                                {"ndmrkjyt", "c", "wpl"},
                                {"x", "gftb", "hqzvm"},
                                {"rtxb", "kpl", "abcd"},
                                {"qlpzh", "dw", "vnsk"},
                                {"wq", "njb", "cxlps"},
                                {"hgyfvd", "y", "sjkmp"},
                                {"fcsa", "zmp", "brtw"},
                                {"ymtvr", "kl", "nxcq"},
                                {"dkb", "pqz", "wfhjl"},
                                {"psnwxqjr", "v", "bmt"},
                                {"cvz", "hmk", "rtgpd"},
                                {"gflkthw", "n", "zxbq"}
                        },
                        "asc",
                        0,
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new String[][]{
                                {"pXr", "aBq", "ZmKd"},
                                {"ZmKqyL", "t", "WvNp"},
                                {"b", "HjKr", "mPsQx"},
                                {"TfWnDv", "c", "LyRz"},
                                {"jHcS", "qM", "wFbNt"},
                                {"QvB", "rTn", "pXkL"},
                                {"rLkPzMtx", "d", "jWq"},
                                {"nG", "sFv", "hBmC"},
                                {"dYvJ", "kL", "zPxQr"},
                                {"WzXqKtR", "m", "bNvS"},
                                {"mFp", "gH", "tYcD"},
                                {"sBhCgN", "v", "qWjK"},
                                {"aE", "nPr", "fXmT"},
                                {"KvtYr", "b", "cLzQ"},
                                {"uMjLp", "w", "kRsN"},
                                {"DqxW", "yZ", "hFtB"},
                                {"iZnFbRc", "p", "gKm"},
                                {"oTy", "jQ", "vSxD"},
                                {"VhSkJmPqX", "r", "nL"},
                                {"gL", "cW", "dKpYr"},
                                {"cRwD", "f", "mNqB"},
                                {"yNpQsB", "t", "jHv"},
                                {"HkmT", "zL", "xWqR"},
                                {"eJvWz", "k", "sMpC"},
                                {"fXrPqLmNtK", "b", "yQ"}
                        },
                        "asc",
                        1,
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new String[][]{
                                {"k4z", "p2m", "x8qw"},
                                {"m9p2q", "t", "r4vn"},
                                {"x", "b7k", "w3z5c"},
                                {"r7w1t5", "h", "d9pq"},
                                {"b3n", "s4j", "k2yf"},
                                {"q8v4", "m", "n6t1r"},
                                {"d2h6f9", "c", "p5wb"},
                                {"z5", "g8r", "j3km"},
                                {"t1j8c3k", "w", "f4z"},
                                {"p6", "v2n", "l9bx"},
                                {"w4m", "q7", "y5dh"},
                                {"n7r2x", "k", "s1cm"},
                                {"f9s", "b4t", "m8vz"},
                                {"c3b8", "r5", "h2pn"},
                                {"v5k1z9m", "d", "j6w"},
                                {"h2d", "x9", "t3qf"},
                                {"j6p4", "n", "k8rc"},
                                {"c3b8", "r5", "a9yx"},
                                {"g8t3r1w", "p", "z2k"},
                                {"y4", "m7c", "w1qs"},
                                {"s9q2n", "f", "v6bp"},
                                {"l7x", "h3k", "d5rm"},
                                {"u3f6", "b", "c8wn"},
                                {"e5m9b", "q", "r1tj"},
                                {"a1z4k8r2", "g", "p3"},
                                {"i2v", "w6", "n4sf"},
                                {"f9s", "b4t", "m8vz"},
                                {"o6w", "k2p", "j7dx"},
                                {"t8h3", "s", "m5qy"},
                                {"o6w", "z9v", "c1nr"},
                                {"k1n7p4q", "b", "x3f"}
                        },
                        "asc",
                        0,
                        Sorters.MERGE
                )
        );
    }

    private static Stream<Arguments> numbers2dShortNoLimitData() {
        return Stream.of(
                Arguments.of(
                        new long[][]{
                                {-23, 14, -8},
                                {-1, 33, -42},
                                {47, -19, 5},
                                {24, 0, -31},
                                {-49, 28, 11},
                                {32, -6, 44},
                                {42, 17, -25},
                                {38, -33, 9},
                                {34, 21, -12},
                                {-22, 10, 39},
                                {-15, -40, 22},
                                {-2, 48, -17},
                                {46, -29, 3},
                                {0, 16, -45},
                                {27, -11, 36},
                                {-22, 25, -4},
                                {45, 7, -30},
                                {7, -24, 19},
                                {-37, 41, -13},
                                {1, -35, 29}
                        },
                        "asc",
                        0,
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new long[][]{
                                {-769, 1240, -3105},
                                {4567, -892, 2150},
                                {4041, 338, -4612},
                                {3326, -2741, 189},
                                {-4306, 3915, -624},
                                {693, -1580, 4422},
                                {-2192, 2874, -395},
                                {-4251, 512, 3688},
                                {3162, -4790, 1034},
                                {-4928, 2261, -1477},
                                {-4485, -302, 4109},
                                {1982, 3547, -2618},
                                {-2808, 1793, 645},
                                {4150, -3844, 1276},
                                {3710, -915, -4203},
                                {-4133, 2498, 781},
                                {-3864, -1629, 3305},
                                {-489, 4672, -2054},
                                {-3187, 940, 2816},
                                {-926, -4510, 1523}
                        },
                        "asc",
                        1,
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new long[][]{
                                {-9, -45, -18},
                                {-34, -72, -11},
                                {-14, -56, -89},
                                {-100, -23, -64},
                                {-60, -8, -41},
                                {-29, -91, -37},
                                {-58, -15, -77},
                                {-82, -50, -6},
                                {-85, -32, -94},
                                {-4, -67, -28},
                                {-9, -45, -62},
                                {-46, -19, -83},
                                {-14, -56, -89},
                                {-100, -79, -12},
                                {-66, -38, -5},
                                {-87, -24, -71},
                                {-27, -95, -48},
                                {-68, -13, -59},
                                {-81, -44, -30},
                                {-53, -88, -17}
                        },
                        "asc",
                        2,
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new long[][]{
                                {111, 42, 168},
                                {175, 19, 93},
                                {101, 154, 27},
                                {116, 85, 190},
                                {94, 132, 11},
                                {90, 64, 177},
                                {164, 28, 105},
                                {93, 149, 56},
                                {141, 73, 184},
                                {182, 16, 121},
                                {33, 196, 78},
                                {68, 109, 45},
                                {130, 52, 161},
                                {82, 173, 24},
                                {117, 39, 146},
                                {69, 188, 61},
                                {71, 14, 135},
                                {15, 126, 98},
                                {8, 163, 47},
                                {155, 81, 192},
                                {194, 34, 119},
                                {67, 144, 22},
                                {41, 95, 171},
                                {153, 60, 128},
                                {151, 112, 36}
                        },
                        "asc",
                        1,
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new long[][]{
                                {91, 24, 63},
                                {36, 78, 12},
                                {84, 19, 55},
                                {100, 42, 87},
                                {12, 69, 31},
                                {58, 95, 16},
                                {46, 11, 82},
                                {64, 53, 27},
                                {16, 88, 49},
                                {7, 34, 71},
                                {92, 60, 23},
                                {54, 15, 96},
                                {45, 73, 28},
                                {38, 62, 14},
                                {59, 21, 84},
                                {56, 47, 9},
                                {44, 81, 35},
                                {38, 62, 79},
                                {86, 29, 52},
                                {28, 94, 41},
                                {35, 17, 68},
                                {48, 76, 33},
                                {93, 5, 57},
                                {52, 64, 22},
                                {41, 39, 90},
                                {19, 83, 46},
                                {45, 73, 28},
                                {37, 18, 74},
                                {8, 51, 97},
                                {37, 89, 25},
                                {15, 43, 66}
                        },
                        "asc",
                        0,
                        Sorters.MERGE
                )
        );
    }

    private static Stream<Arguments> numbersNearlySortedNoLimitData() {
        return Stream.of(
                Arguments.of(
                        new long[]{
                                -49, -46, -44, -32, -39, -37, -34, -41, -29, -27,
                                -25, -22, -22, -19, -17, -15, -12, -10, -8, 0,
                                -3, -1, -5, 2, 4, 7, 9, 11, 13, 15,
                                17, 19, 21, 24, 26, 44, 29, 32, 34, 36,
                                38, 40, 42, 27, 45, 46, 47, 48, 49, 51
                        },
                        "asc",
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new long[]{
                                -4928, -4710, -4485, -4306, -4251, -4133, -2192, -3520, -3187, -2808,
                                -2455, -3864, -1840, -1512, -1205, -926, -769, -489, -214, -35,
                                84, 219, 412, 693, 2245, 1180, 1422, 1690, 1982, 945,
                                2510, 2784, 3015, 3162, 3326, 3540, 3710, 3895, 4041, 4150,
                                4288, 4877, 4475, 4567, 4620, 4712, 4805, 4390, 4931, 4994
                        },
                        "asc",
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new long[]{
                                -1, -2, -17, -6, -8, -9, -9, -11, -14, -14,
                                -4, -19, -21, -23, -25, -27, -29, -32, -34, -36,
                                -39, -53, -44, -46, -48, -51, -41, -55, -58, -60,
                                -62, -64, -66, -68, -71, -73, -75, -77, -93, -81,
                                -82, -85, -87, -89, -91, -79, -95, -97, -99, -100
                        },
                        "desc",
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new long[]{
                                198, 194, 189, 185, 164, 178, 175, 171, 168, 182,
                                160, 155, 153, 151, 147, 117, 141, 136, 133, 130,
                                126, 122, 144, 116, 111, 108, 105, 101, 98, 94,
                                93, 90, 86, 59, 78, 74, 71, 69, 67, 64,
                                82, 54, 48, 45, 45, 38, 33, 27, 15, 8
                        },
                        "desc",
                        Sorters.INSERTION
                )
        );
    }

    private static Stream<Arguments> stringsNearlySortedNoLimitData() {
        return Stream.of(
                Arguments.of(
                        new String[]{
                                "abk", "afjqr", "amz", "dkw", "bhtxz", "bqp", "cjdks", "cmv", "bcx", "drpql",
                                "elmbk", "erz", "fcsa", "fmya", "gbi", "gflkt", "gnr", "hgyfv", "lvd", "ipk",
                                "jlm", "jqx", "kpzmn", "kxfq", "hwo", "m", "mrz", "ndmrk", "nwzck", "ojrnm",
                                "omq", "psnwx", "pxuiz", "qlpzh", "qnbva", "rtxb", "wq", "sydx", "tpfw", "trgv",
                                "up", "vlypd", "vrk", "sydx", "x", "xmp", "ymtvr", "zncbq", "zrtpl", "zwk"
                        },
                        "asc",
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new String[]{
                                "0xP7c", "1bR4", "2cZp", "3kM9", "4vB9", "C9mX", "6nT8", "7wL1", "8rX5", "9dF4n",
                                "A3mK", "B8sK", "5dQ2", "DqxW", "E4rT", "F1bJ", "G5mX1", "H2jK8", "J7vP", "K",
                                "L2nR", "M3pQ", "N6tW", "U1gM6", "QvB", "R4wD", "S8kV", "T6gK9", "P9w", "Z9xQ",
                                "a7B2k", "b8J", "c4Xn", "d0Nr", "eN4w", "f5S", "g8C2r", "h7Wp", "jHcS", "s9Q2n",
                                "n8", "p6Z8y", "qR2zT", "r2Z4k", "m3pL8", "tL3cQ", "u3F6", "v4R", "w6tY", "y7D0p"
                        },
                        "asc",
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new String[]{
                                "zrtpl", "zncbq", "vrk", "x", "wq", "wq", "ymtvr", "vlypd", "up", "trgv",
                                "tpfw", "sydx", "rtxb", "qnbva", "qlpzh", "m", "psnwx", "ojrnm", "nwzck", "ndmrk",
                                "mrz", "pxuiz", "lvd", "kxfq", "kpzmn", "jqx", "jlm", "ipk", "hwo", "hgyfv",
                                "gnr", "gflkt", "gbi", "fmya", "bvs", "erz", "elmbk", "dkw", "cvz", "cmv",
                                "cjdks", "fcsa", "bhtxz", "bhtxz", "amz", "afjqr", "abk", "aac", "aab", "a"
                        },
                        "desc",
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new String[]{
                                "z5", "y4", "x", "w4m", "p6", "u3f6", "t8h3", "s9q2n", "r7w1t", "q8v4",
                                "v5k1z", "o6w", "n7r2x", "m9p2q", "k4z", "j6p4", "f9s", "d2h6f", "c3b8", "a1z4k",
                                "ZmKqy", "WzXqK", "P9w", "U1gM6", "TfWnD", "R4wD", "QvB", "VhSkJ", "N8kL", "M3pQ",
                                "KvtYr", "J7vP", "HkmT", "G5mX1", "F1bJ", "E4rT", "DqxW", "C9mX", "6nT8", "A3mK",
                                "9dF4n", "8rX5", "7wL1", "B8sK", "5dQ2", "4vB9", "3kM9", "2cZp", "1bR4", "0xP7c"
                        },
                        "desc",
                        Sorters.INSERTION
                )
        );
    }

    private static Stream<Arguments> strings2dNearlySortedNoLimitData() {
        return Stream.of(
                Arguments.of(
                        new String[][]{
                                {"kxfq", "abk", "mrtwzx"},
                                {"qzvkn", "afjqr", "tpa"},
                                {"zrtpl", "amz", "yckn"},
                                {"qnbva", "dkw", "flxwo"},
                                {"cjdks", "bhtxz", "uvmpt"},
                                {"hwo", "bqp", "rlt"},
                                {"pxuiz", "cjdks", "dfjhy"},
                                {"trgv", "cmv", "bqsxp"},
                                {"elmbk", "bcx", "np"},
                                {"sydx", "drpql", "ocwvn"},
                                {"afjqr", "elmbk", "kltz"},
                                {"up", "erz", "hynqd"},
                                {"nwzck", "fcsa", "sxdf"},
                                {"gbi", "fmya", "tczkm"},
                                {"vlypd", "gbi", "mnbs"},
                                {"sydx", "gflkt", "pqw"},
                                {"ojrnm", "gnr", "yvfhl"},
                                {"dkw", "hgyfv", "ax"},
                                {"bhtxz", "lvd", "glk"},
                                {"fmya", "ipk", "jrdtp"},
                                {"rtxb", "jlm", "zmwq"},
                                {"kpzmn", "jqx", "dfrt"},
                                {"wq", "kpzmn", "cxlps"},
                                {"hgyfv", "kxfq", "mbqrk"},
                                {"jlm", "hwo", "pkn"},
                                {"zncbq", "m", "fght"},
                                {"tpfw", "mrz", "qlyzd"},
                                {"bvs", "ndmrk", "nmfxh"},
                                {"ndmrk", "nwzck", "wpl"},
                                {"x", "ojrnm", "hqzvm"},
                                {"qlpzh", "omq", "vnsk"},
                                {"wq", "psnwx", "cxlps"},
                                {"hgyfv", "pxuiz", "sjkmp"},
                                {"fcsa", "qlpzh", "brtw"},
                                {"ymtvr", "qnbva", "nxcq"},
                                {"dkb", "rtxb", "wfhjl"},
                                {"psnwx", "wq", "bmt"},
                                {"cvz", "sydx", "rtgpd"},
                                {"gflkt", "tpfw", "zxbq"},
                                {"pkn", "trgv", "dhf"},
                                {"mrtw", "up", "qlyz"},
                                {"tpa", "vlypd", "bvgx"},
                                {"flx", "vrk", "rxj"},
                                {"uvm", "sydx", "ctb"},
                                {"rlt", "x", "skw"},
                                {"dfjh", "xmp", "kpl"},
                                {"bqmx", "ymtvr", "hv"},
                                {"ocwv", "zncbq", "njb"},
                                {"klt", "zrtpl", "bsm"},
                                {"hynq", "zwk", "jkr"}
                        },
                        "asc",
                        1,
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new String[][]{
                                {"a7B2k", "P3m", "0xP7c"},
                                {"Z9xQ", "v4R", "1bR4"},
                                {"m3pL8", "G0", "2cZp"},
                                {"K", "t7WfJ", "3kM9"},
                                {"w6tY", "B8sK", "4vB9"},
                                {"9dF4n", "q", "C9mX"},
                                {"qR2zT", "M3", "6nT8"},
                                {"b8J", "c4Xn", "7wL1"},
                                {"0xP7c", "k", "8rX5"},
                                {"eN4w", "H1j", "9dF4n"},
                                {"U1gM6", "z2", "A3mK"},
                                {"f5S", "W3kL", "B8sK"},
                                {"H2jK8", "n", "5dQ2"},
                                {"y7D0p", "C9m", "DqxW"},
                                {"4vB9", "g5X", "E4rT"},
                                {"tL3cQ", "A", "F1bJ"},
                                {"n8", "Y6pV", "G5mX1"},
                                {"G5mX1", "w", "H2jK8"},
                                {"r2Z4k", "P7", "J7vP"},
                                {"P9w", "x3N", "K"},
                                {"pXr", "aBq", "L2nR"},
                                {"ZmKqy", "t", "M3pQ"},
                                {"b", "HjKr", "N6tW"},
                                {"TfWnD", "c", "U1gM6"},
                                {"jHcS", "qM", "QvB"},
                                {"QvB", "rTn", "R4wD"},
                                {"rLkPz", "d", "S8kV"},
                                {"nG", "sFv", "T6gK9"},
                                {"dYvJ", "kL", "P9w"},
                                {"WzXqK", "m", "Z9xQ"},
                                {"mFp", "gH", "a7B2k"},
                                {"sBhCg", "v", "b8J"},
                                {"aE", "nPr", "c4Xn"},
                                {"KvtYr", "b", "d0Nr"},
                                {"uMjLp", "w", "eN4w"},
                                {"DqxW", "yZ", "f5S"},
                                {"iZnFb", "p", "g8C2r"},
                                {"oTy", "jQ", "h7Wp"},
                                {"VhSkJ", "r", "jHcS"},
                                {"gL", "cW", "s9Q2n"},
                                {"cRwD", "f", "n8"},
                                {"yNpQs", "t", "p6Z8y"},
                                {"HkmT", "zL", "qR2zT"},
                                {"eJvWz", "k", "r2Z4k"},
                                {"fXrPq", "b", "m3pL8"},
                                {"k4z", "p2m", "tL3cQ"},
                                {"m9p2q", "t", "u3F6"},
                                {"x", "b7k", "v4R"},
                                {"r7w1t", "h", "w6tY"},
                                {"b3n", "s4j", "y7D0p"}
                        },
                        "asc",
                        2,
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new String[][]{
                                {"zrtpl", "kpl", "zmwq"},
                                {"zncbq", "hv", "dfrt"},
                                {"vrk", "njb", "cxlps"},
                                {"x", "t", "mbqrk"},
                                {"wq", "wxcv", "pkn"},
                                {"wq", "r", "fght"},
                                {"ymtvr", "bsm", "qlyzd"},
                                {"vlypd", "jkr", "nmfxh"},
                                {"up", "c", "wpl"},
                                {"trgv", "gftb", "hqzvm"},
                                {"tpfw", "kpl", "abcd"},
                                {"sydx", "dw", "vnsk"},
                                {"rtxb", "njb", "cxlps"},
                                {"qnbva", "y", "sjkmp"},
                                {"qlpzh", "zmp", "brtw"},
                                {"m", "kl", "nxcq"},
                                {"psnwx", "pqz", "wfhjl"},
                                {"ojrnm", "v", "bmt"},
                                {"nwzck", "hmk", "rtgpd"},
                                {"ndmrk", "n", "zxbq"},
                                {"mrz", "bpl", "mrtw"},
                                {"pxuiz", "qzv", "tpa"},
                                {"lvd", "dh", "yckn"},
                                {"kxfq", "sjr", "flxwo"},
                                {"kpzmn", "g", "uvmpt"},
                                {"jqx", "nxz", "rlt"},
                                {"jlm", "vca", "dfjhy"},
                                {"ipk", "kwm", "bqsxp"},
                                {"hwo", "jrtz", "np"},
                                {"hgyfv", "ahf", "ocwvn"},
                                {"gnr", "um", "kltz"},
                                {"gflkt", "bvgx", "hynqd"},
                                {"gbi", "p", "sxdf"},
                                {"fmya", "wlq", "tczkm"},
                                {"bvs", "rxj", "mnbs"},
                                {"erz", "zkg", "pqw"},
                                {"elmbk", "ctb", "yvfhl"},
                                {"dkw", "qmp", "ax"},
                                {"cvz", "nv", "glk"},
                                {"cmv", "skw", "jrdtp"},
                                {"cjdks", "dfr", "wmb"},
                                {"fcsa", "zmp", "brtw"},
                                {"bhtxz", "klq", "fhn"},
                                {"bhtxz", "vgp", "trw"},
                                {"amz", "pkn", "dyr"},
                                {"afjqr", "sjb", "cxt"},
                                {"abk", "mvr", "qzl"},
                                {"aac", "hlk", "nwp"},
                                {"aab", "ftg", "bjq"},
                                {"a", "rxm", "kcd"}
                        },
                        "desc",
                        0,
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new String[][]{
                                {"k4z", "z5", "x8qw"},
                                {"m9p2q", "y4", "r4vn"},
                                {"x", "x", "w3z5c"},
                                {"r7w1t", "w4m", "d9pq"},
                                {"b3n", "p6", "k2yf"},
                                {"q8v4", "u3f6", "n6t1r"},
                                {"d2h6f", "t8h3", "p5wb"},
                                {"z5", "s9q2n", "j3km"},
                                {"t1j8c", "r7w1t", "f4z"},
                                {"p6", "q8v4", "l9bx"},
                                {"w4m", "v5k1z", "y5dh"},
                                {"n7r2x", "o6w", "s1cm"},
                                {"f9s", "n7r2x", "m8vz"},
                                {"c3b8", "m9p2q", "h2pn"},
                                {"v5k1z", "k4z", "j6w"},
                                {"h2d", "j6p4", "t3qf"},
                                {"j6p4", "f9s", "k8rc"},
                                {"c3b8", "d2h6f", "a9yx"},
                                {"g8t3r", "c3b8", "z2k"},
                                {"y4", "a1z4k", "w1qs"},
                                {"s9q2n", "ZmKqy", "v6bp"},
                                {"l7x", "WzXqK", "d5rm"},
                                {"u3f6", "P9w", "c8wn"},
                                {"e5m9b", "U1gM6", "r1tj"},
                                {"a1z4k", "TfWnD", "p3"},
                                {"i2v", "R4wD", "n4sf"},
                                {"f9s", "QvB", "m8vz"},
                                {"o6w", "VhSkJ", "j7dx"},
                                {"t8h3", "N8kL", "m5qy"},
                                {"o6w", "M3pQ", "c1nr"},
                                {"k1n7p", "KvtYr", "x3f"},
                                {"pXr", "J7vP", "ZmKd"},
                                {"ZmKqy", "HkmT", "WvNp"},
                                {"b", "G5mX1", "mPsQx"},
                                {"TfWnD", "F1bJ", "LyRz"},
                                {"jHcS", "E4rT", "wFbNt"},
                                {"QvB", "DqxW", "pXkL"},
                                {"rLkPz", "C9mX", "jWq"},
                                {"nG", "6nT8", "hBmC"},
                                {"dYvJ", "A3mK", "zPxQr"},
                                {"WzXqK", "9dF4n", "bNvS"},
                                {"mFp", "8rX5", "tYcD"},
                                {"sBhCg", "7wL1", "qWjK"},
                                {"aE", "B8sK", "fXmT"},
                                {"KvtYr", "5dQ2", "cLzQ"},
                                {"uMjLp", "4vB9", "kRsN"},
                                {"DqxW", "3kM9", "hFtB"},
                                {"iZnFb", "2cZp", "gKm"},
                                {"oTy", "1bR4", "vSxD"},
                                {"VhSkJ", "0xP7c", "nL"}
                        },
                        "desc",
                        1,
                        Sorters.INSERTION
                )
        );
    }

    private static Stream<Arguments> numbers2dNearlySortedNoLimitData() {
        return Stream.of(
                Arguments.of(
                        new long[][]{
                                {-49, 14, -8},
                                {-46, 33, -42},
                                {-44, -19, 5},
                                {-32, 0, -31},
                                {-39, 28, 11},
                                {-37, -6, 44},
                                {-34, 17, -25},
                                {-41, -33, 9},
                                {-29, 21, -12},
                                {-27, 10, 39},
                                {-25, -40, 22},
                                {-22, 48, -17},
                                {-22, -29, 3},
                                {-19, 16, -45},
                                {-17, -11, 36},
                                {-15, 25, -4},
                                {-12, 7, -30},
                                {-10, -24, 19},
                                {-8, 41, -13},
                                {0, -35, 29},
                                {-3, 12, -18},
                                {-1, 37, -6},
                                {-5, -14, 41},
                                {2, 29, -33},
                                {4, -21, 15},
                                {7, 44, -27},
                                {9, -8, 32},
                                {11, 19, -46},
                                {13, -38, 4},
                                {15, 23, -11},
                                {17, -5, 28},
                                {19, 46, -15},
                                {21, -31, 38},
                                {24, 8, -22},
                                {26, -43, 16},
                                {44, 34, -9},
                                {29, -12, 45},
                                {32, 20, -37},
                                {34, -26, 13},
                                {36, 39, -2},
                                {38, -17, 25},
                                {40, 6, -44},
                                {42, -34, 18},
                                {27, 30, -21},
                                {45, -1, 35},
                                {46, 22, -14},
                                {47, -28, 40},
                                {48, 15, -39},
                                {49, -45, 7},
                                {51, 31, -23}
                        },
                        "asc",
                        0,
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new long[][]{
                                {1240, -4928, -3105},
                                {-892, -4710, 2150},
                                {338, -4485, -4612},
                                {-2741, -4306, 189},
                                {3915, -4251, -624},
                                {-1580, -4133, 4422},
                                {2874, -2192, -395},
                                {512, -3520, 3688},
                                {-4790, -3187, 1034},
                                {2261, -2808, -1477},
                                {-302, -2455, 4109},
                                {3547, -3864, -2618},
                                {1793, -1840, 645},
                                {-3844, -1512, 1276},
                                {-915, -1205, -4203},
                                {2498, -926, 781},
                                {-1629, -769, 3305},
                                {4672, -489, -2054},
                                {940, -214, 2816},
                                {-4510, -35, 1523},
                                {1120, 84, -3340},
                                {-2910, 219, 1845},
                                {4100, 412, -720},
                                {-560, 693, 2930},
                                {2340, 2245, -1680},
                                {-4020, 1180, 510},
                                {1650, 1422, -3920},
                                {-1380, 1690, 4250},
                                {3480, 1982, -240},
                                {-2210, 945, 1990},
                                {780, 2510, -4410},
                                {-3560, 2784, 2610},
                                {1920, 3015, -1180},
                                {4390, 3162, 340},
                                {-2790, 3326, 3780},
                                {1040, 3540, -2950},
                                {-4680, 3710, 1430},
                                {2610, 3895, -860},
                                {-1190, 4041, 4020},
                                {3820, 4150, -3170},
                                {-2460, 4288, 2290},
                                {1570, 4877, -4550},
                                {-3890, 4475, 810},
                                {2940, 4567, -1730},
                                {-620, 4620, 3540},
                                {4210, 4712, -2380},
                                {-1840, 4805, 1290},
                                {3170, 4390, -3640},
                                {-4320, 4931, 2760},
                                {650, 4994, -1090}
                        },
                        "asc",
                        1,
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new long[][]{
                                {-9, -45, -1},
                                {-34, -72, -2},
                                {-14, -56, -17},
                                {-100, -23, -6},
                                {-60, -8, -8},
                                {-29, -91, -9},
                                {-58, -15, -9},
                                {-82, -50, -11},
                                {-85, -32, -14},
                                {-4, -67, -14},
                                {-9, -45, -4},
                                {-46, -19, -19},
                                {-14, -56, -21},
                                {-100, -79, -23},
                                {-66, -38, -25},
                                {-87, -24, -27},
                                {-27, -95, -29},
                                {-68, -13, -32},
                                {-81, -44, -34},
                                {-53, -88, -36},
                                {-12, -63, -39},
                                {-37, -28, -53},
                                {-74, -51, -44},
                                {-19, -90, -46},
                                {-61, -33, -48},
                                {-43, -7, -51},
                                {-92, -69, -41},
                                {-25, -42, -55},
                                {-56, -16, -58},
                                {-83, -77, -60},
                                {-31, -54, -62},
                                {-64, -10, -64},
                                {-7, -86, -66},
                                {-48, -29, -68},
                                {-76, -61, -71},
                                {-15, -39, -73},
                                {-52, -94, -75},
                                {-88, -22, -77},
                                {-35, -71, -93},
                                {-69, -47, -81},
                                {-21, -83, -82},
                                {-59, -36, -85},
                                {-96, -14, -87},
                                {-40, -68, -89},
                                {-73, -27, -91},
                                {-11, -59, -79},
                                {-49, -92, -95},
                                {-84, -31, -97},
                                {-28, -75, -99},
                                {-62, -18, -100}
                        },
                        "desc",
                        2,
                        Sorters.INSERTION
                ),
                Arguments.of(
                        new long[][]{
                                {111, 198, 168},
                                {175, 194, 93},
                                {101, 189, 27},
                                {116, 185, 190},
                                {94, 164, 11},
                                {90, 178, 177},
                                {164, 175, 105},
                                {93, 171, 56},
                                {141, 168, 184},
                                {182, 182, 121},
                                {33, 160, 78},
                                {68, 155, 45},
                                {130, 153, 161},
                                {82, 151, 24},
                                {117, 147, 146},
                                {69, 117, 61},
                                {71, 141, 135},
                                {15, 136, 98},
                                {8, 133, 47},
                                {155, 130, 192},
                                {194, 126, 119},
                                {67, 122, 22},
                                {41, 144, 171},
                                {153, 116, 128},
                                {151, 111, 36},
                                {24, 108, 88},
                                {139, 105, 14},
                                {76, 101, 163},
                                {187, 98, 52},
                                {49, 94, 129},
                                {112, 93, 71},
                                {166, 90, 195},
                                {38, 86, 83},
                                {145, 59, 29},
                                {61, 78, 157},
                                {190, 74, 43},
                                {84, 71, 118},
                                {127, 69, 66},
                                {19, 67, 142},
                                {173, 64, 97},
                                {55, 82, 181},
                                {134, 54, 31},
                                {92, 48, 104},
                                {179, 45, 68},
                                {46, 45, 150},
                                {121, 38, 17},
                                {77, 33, 138},
                                {162, 27, 59},
                                {28, 15, 113},
                                {108, 8, 74}
                        },
                        "desc",
                        1,
                        Sorters.INSERTION
                )
        );
    }

    private static Stream<Arguments> numbersRandomLowLimit() {
        return Stream.of(
                Arguments.of(
                        new long[]{
                                37, -14, 48, 3, -42, 19, -8, 25, -31, 44,
                                -49, 12, 0, 33, -27, 41, -6, 17, -38, 29,
                                8, -19, 46, -2, 22, -45, 15, -33, 39, -11,
                                28, -24, 5, 49, -16, 31, -40, 14, -7, 23,
                                -29, 36, -1, 18, -47, 10, 43, -22, 6, -35
                        },
                        "asc",
                        Sorters.SELECTION
                ),
                Arguments.of(
                        new long[]{
                                3842, -1957, 4610, -4289, 715, 2934, -3618, 128, -842, 4195,
                                -2714, 1529, -4903, 3106, 642, -1385, 4821, -2260, 1894, -3491,
                                2478, -619, 3964, -4512, 983, -1742, 4350, 217, -3084, 1653,
                                -4096, 2819, -534, 3427, -2548, 1176, 4703, -1209, 591, -3825,
                                2064, -4671, 3290, -148, 4012, -2936, 1345, -3270, 869, 2615
                        },
                        "asc",
                        Sorters.SELECTION
                ),
                Arguments.of(
                        new long[]{
                                -47, -12, -88, -3, -65, -29, -94, -18, -53, -71,
                                -9, -82, -36, -61, -24, -99, -15, -42, -77, -5,
                                -68, -31, -90, -12, -56, -21, -85, -48, -7, -74,
                                -39, -96, -16, -63, -27, -80, -44, -100, -19, -58,
                                -33, -71, -8, -51, -92, -22, -66, -14, -45, -29
                        },
                        "desc",
                        Sorters.SELECTION
                ),
                Arguments.of(
                        new long[]{
                                142, 37, 189, 64, 11, 173, 95, 28, 156, 82,
                                198, 49, 121, 7, 164, 73, 134, 58, 18, 191,
                                106, 44, 179, 67, 151, 23, 88, 162, 31, 115,
                                76, 194, 52, 138, 14, 169, 91, 40, 127, 64,
                                183, 29, 102, 55, 147, 8, 173, 86, 119, 34
                        },
                        "desc",
                        Sorters.SELECTION
                )
        );
    }

    private static Stream<Arguments> stringsRandomLowLimit() {
        return Stream.of(
                Arguments.of(
                        new String[]{
                                "qxmt", "b", "rplzkw", "vn", "hfjgdsy", "ktc", "mwpqxb", "za", "dflr", "sygnb",
                                "w", "jcktv", "plmh", "xbnzqr", "gfd", "tvyso", "nk", "bcwjlp", "mrqa", "uhf",
                                "zpk", "cfnx", "lqbwm", "r", "vjdth", "gkm", "sxpq", "twnr", "ybl", "fchzd",
                                "kjv", "nmpq", "dwtxb", "h", "czrly", "qvs", "bfmk", "xwt", "pjng", "rmkc",
                                "vgz", "lhyq", "skd", "tpbx", "mrn", "cwfj", "qzl", "bdx", "hptv", "gnks"
                        },
                        "asc",
                        Sorters.SELECTION
                ),
                Arguments.of(
                        new String[]{
                                "k9B2", "3xQm", "Z7pR", "a4Tn", "M1wK", "8cFv", "p6Ld", "H2yS", "0bXr", "t5Gj",
                                "R8nW", "d2Kp", "5mBz", "Y4vC", "g1Qt", "9jHs", "N3fX", "u7Mq", "2wZr", "L6cV",
                                "e0Pn", "7tBk", "W5xG", "c8Jm", "4rDy", "K2vL", "m9Qs", "6hNf", "B1zT", "y3Wp",
                                "1gRd", "S4kM", "q7Cb", "8pVx", "J5nH", "f2Lw", "3zYt", "D9mB", "v6Xr", "0kFq",
                                "T8bP", "h1Nc", "5wKj", "G4rZ", "x7Lm", "2sQd", "P9vF", "n6Gy", "8mXt", "C3hW"
                        },
                        "asc",
                        Sorters.SELECTION
                ),
                Arguments.of(
                        new String[]{
                                "mvq", "zrt", "bnk", "qpx", "fhd", "wlg", "cjt", "syx", "krm", "dpv",
                                "hnb", "txc", "lqw", "gfk", "mvq", "rsv", "pjz", "bdt", "xwm", "cnr",
                                "kfl", "zrt", "ydp", "qmz", "hwx", "bsj", "nkt", "fvq", "trp", "glc",
                                "wxc", "rnb", "mjt", "dqs", "krm", "vzk", "plx", "cgf", "jht", "xpb",
                                "bnk", "skm", "qwy", "fnt", "lzr", "hcv", "dmx", "tgb", "rwq", "pks"
                        },
                        "desc",
                        Sorters.SELECTION
                ),
                Arguments.of(
                        new String[]{
                                "q4W", "7mN", "K2r", "b9X", "P5t", "1cZ", "v8L", "D3h", "f6Y", "9sB",
                                "M7k", "x2P", "4nQ", "G8j", "r1V", "0dW", "T6m", "c3K", "7mN", "H5z",
                                "w9F", "2pT", "J4x", "n8R", "6vC", "L1b", "d7S", "Y3q", "5kM", "b9X",
                                "R2g", "8tH", "m6D", "S0n", "z4J", "3fW", "K2r", "p9V", "C7y", "1hQ",
                                "u5B", "N8c", "4xL", "V2m", "g6T", "0qR", "F9p", "k3Z", "7wJ", "P5t"
                        },
                        "desc",
                        Sorters.SELECTION
                )
        );
    }

    private static Stream<Arguments> strings2dRandomLowLimit() {
        return Stream.of(
                Arguments.of(
                        new String[][]{
                                {"kxf", "qxmt", "bpl"},
                                {"mrt", "b", "wzx"},
                                {"qzv", "rplzkw", "tpa"},
                                {"zrt", "vn", "yck"},
                                {"qnb", "hfjgdsy", "flx"},
                                {"cjd", "ktc", "uvm"},
                                {"hwo", "mwpqxb", "rlt"},
                                {"pxu", "za", "dfj"},
                                {"trg", "dflr", "bqs"},
                                {"elm", "sygnb", "npx"},
                                {"syd", "w", "ocw"},
                                {"afj", "jcktv", "klt"},
                                {"upq", "plmh", "hyn"},
                                {"nwz", "xbnzqr", "sxd"},
                                {"gbi", "gfd", "tcz"},
                                {"vly", "tvyso", "mnb"},
                                {"ojr", "nk", "pqw"},
                                {"dkw", "bcwjlp", "yvf"},
                                {"bht", "mrqa", "glk"},
                                {"fmy", "uhf", "jrd"},
                                {"rtx", "zpk", "zmw"},
                                {"kpz", "cfnx", "dfr"},
                                {"wqm", "lqbwm", "cxl"},
                                {"hgy", "r", "mbq"},
                                {"jlm", "vjdth", "pkn"},
                                {"znc", "gkm", "fgh"},
                                {"tpf", "sxpq", "qly"},
                                {"bvs", "twnr", "nmf"},
                                {"ndm", "ybl", "wpl"},
                                {"xrt", "fchzd", "hqz"},
                                {"qlp", "kjv", "vns"},
                                {"fcs", "nmpq", "sjk"},
                                {"ymt", "dwtxb", "brt"},
                                {"dkb", "h", "nxc"},
                                {"psn", "czrly", "wfh"},
                                {"cvz", "qvs", "bmt"},
                                {"gfl", "bfmk", "rtg"},
                                {"pkx", "xwt", "zxb"},
                                {"mrw", "pjng", "dhf"},
                                {"tpv", "rmkc", "bvg"},
                                {"fln", "vgz", "rxj"},
                                {"uvc", "lhyq", "ctb"},
                                {"rld", "skd", "skw"},
                                {"dfk", "tpbx", "kpl"},
                                {"bqm", "mrn", "hvp"},
                                {"ocx", "cwfj", "njb"},
                                {"kls", "qzl", "bsm"},
                                {"hym", "bdx", "jkr"},
                                {"wgb", "hptv", "dcn"},
                                {"vkr", "gnks", "qmf"}
                        },
                        "asc",
                        1,
                        Sorters.SELECTION
                ),
                Arguments.of(
                        new String[][]{
                                {"a7B", "P3m", "k9B2"},
                                {"Z9x", "v4R", "3xQm"},
                                {"m3p", "G0k", "Z7pR"},
                                {"K2q", "t7W", "a4Tn"},
                                {"w6t", "B8s", "M1wK"},
                                {"9dF", "q1V", "8cFv"},
                                {"qR2", "M3d", "p6Ld"},
                                {"b8J", "c4X", "H2yS"},
                                {"0xP", "k5N", "0bXr"},
                                {"eN4", "H1j", "t5Gj"},
                                {"U1g", "z2C", "R8nW"},
                                {"f5S", "W3k", "d2Kp"},
                                {"H2j", "n6P", "5mBz"},
                                {"y7D", "C9m", "Y4vC"},
                                {"4vB", "g5X", "g1Qt"},
                                {"tL3", "A8f", "9jHs"},
                                {"n8M", "Y6p", "N3fX"},
                                {"G5m", "w0R", "u7Mq"},
                                {"r2Z", "P7t", "2wZr"},
                                {"P9w", "x3N", "L6cV"},
                                {"pXr", "aBq", "e0Pn"},
                                {"ZmK", "t4L", "7tBk"},
                                {"b5C", "HjK", "W5xG"},
                                {"TfW", "c9M", "c8Jm"},
                                {"jHc", "qM1", "4rDy"},
                                {"QvB", "rTn", "K2vL"},
                                {"rLk", "d7S", "m9Qs"},
                                {"nG4", "sFv", "6hNf"},
                                {"dYv", "kL8", "B1zT"},
                                {"WzX", "m2Q", "y3Wp"},
                                {"mFp", "gH6", "1gRd"},
                                {"sBh", "v3D", "S4kM"},
                                {"aE9", "nPr", "q7Cb"},
                                {"Kvt", "b1J", "8pVx"},
                                {"uMj", "w5Z", "J5nH"},
                                {"Dqx", "yZ0", "f2Lw"},
                                {"iZn", "p4K", "3zYt"},
                                {"oTy", "jQ7", "D9mB"},
                                {"VhS", "r2W", "v6Xr"},
                                {"gL8", "cW9", "0kFq"},
                                {"cRw", "f6T", "T8bP"},
                                {"yNp", "t0G", "h1Nc"},
                                {"Hkm", "zL4", "5wKj"},
                                {"eJv", "k3B", "G4rZ"},
                                {"fXr", "b8V", "x7Lm"},
                                {"k4z", "p2m", "2sQd"},
                                {"m9p", "t5r", "P9vF"},
                                {"x1c", "b7k", "n6Gy"},
                                {"r7w", "h3q", "8mXt"},
                                {"b3n", "s4j", "C3hW"}
                        },
                        "asc",
                        2,
                        Sorters.SELECTION
                ),
                Arguments.of(
                        new String[][]{
                                {"mvq", "kpl", "zmw"},
                                {"zrt", "hvk", "dfr"},
                                {"bnk", "njb", "cxl"},
                                {"qpx", "tmr", "mbq"},
                                {"fhd", "wxc", "pkn"},
                                {"wlg", "rgt", "fgh"},
                                {"cjt", "bsm", "qly"},
                                {"syx", "jkr", "nmf"},
                                {"krm", "cvb", "wpl"},
                                {"dpv", "gft", "hqz"},
                                {"hnb", "kpl", "abc"},
                                {"txc", "dwq", "vns"},
                                {"lqw", "njb", "cxl"},
                                {"gfk", "ytp", "sjk"},
                                {"mvq", "zmp", "brt"},
                                {"rsv", "klx", "nxc"},
                                {"pjz", "pqz", "wfh"},
                                {"bdt", "vmk", "bmt"},
                                {"xwm", "hmk", "rtg"},
                                {"cnr", "nvr", "zxb"},
                                {"kfl", "bpl", "mrt"},
                                {"zrt", "qzv", "tpa"},
                                {"ydp", "dhn", "yck"},
                                {"qmz", "sjr", "flx"},
                                {"hwx", "gnp", "uvm"},
                                {"bsj", "nxz", "rlt"},
                                {"nkt", "vca", "dfj"},
                                {"fvq", "kwm", "bqs"},
                                {"trp", "jrt", "npq"},
                                {"glc", "ahf", "ocw"},
                                {"wxc", "umk", "klt"},
                                {"rnb", "bvg", "hyn"},
                                {"mjt", "pqr", "sxd"},
                                {"dqs", "wlq", "tcz"},
                                {"krm", "rxj", "mnb"},
                                {"vzk", "zkg", "pqw"},
                                {"plx", "ctb", "yvf"},
                                {"cgf", "qmp", "axd"},
                                {"jht", "nvr", "glk"},
                                {"xpb", "skw", "jrd"},
                                {"bnk", "dfr", "wmb"},
                                {"skm", "zmp", "brt"},
                                {"qwy", "klq", "fhn"},
                                {"fnt", "vgp", "trw"},
                                {"lzr", "pkn", "dyr"},
                                {"hcv", "sjb", "cxt"},
                                {"dmx", "mvr", "qzl"},
                                {"tgb", "hlk", "nwp"},
                                {"rwq", "ftg", "bjq"},
                                {"pks", "rxm", "kcd"}
                        },
                        "desc",
                        0,
                        Sorters.SELECTION
                ),
                Arguments.of(
                        new String[][]{
                                {"k4z", "q4W", "x8q"},
                                {"m9p", "7mN", "r4v"},
                                {"x2d", "K2r", "w3z"},
                                {"r7w", "b9X", "d9p"},
                                {"b3n", "P5t", "k2y"},
                                {"q8v", "1cZ", "n6t"},
                                {"d2h", "v8L", "p5w"},
                                {"z5k", "D3h", "j3k"},
                                {"t1j", "f6Y", "f4z"},
                                {"p6m", "9sB", "l9b"},
                                {"w4m", "M7k", "y5d"},
                                {"n7r", "x2P", "s1c"},
                                {"f9s", "4nQ", "m8v"},
                                {"c3b", "G8j", "h2p"},
                                {"v5k", "r1V", "j6w"},
                                {"h2d", "0dW", "t3q"},
                                {"j6p", "T6m", "k8r"},
                                {"c3b", "c3K", "a9y"},
                                {"g8t", "7mN", "z2k"},
                                {"y4x", "H5z", "w1q"},
                                {"s9q", "w9F", "v6b"},
                                {"l7x", "2pT", "d5r"},
                                {"u3f", "J4x", "c8w"},
                                {"e5m", "n8R", "r1t"},
                                {"a1z", "6vC", "p3k"},
                                {"i2v", "L1b", "n4s"},
                                {"f9s", "d7S", "m8v"},
                                {"o6w", "Y3q", "j7d"},
                                {"t8h", "5kM", "m5q"},
                                {"o6w", "b9X", "c1n"},
                                {"k1n", "R2g", "x3f"},
                                {"pXr", "8tH", "ZmK"},
                                {"ZmK", "m6D", "WvN"},
                                {"b7Q", "S0n", "mPs"},
                                {"TfW", "z4J", "LyR"},
                                {"jHc", "3fW", "wFb"},
                                {"QvB", "K2r", "pXk"},
                                {"rLk", "p9V", "jWq"},
                                {"nG4", "C7y", "hBm"},
                                {"dYv", "1hQ", "zPx"},
                                {"WzX", "u5B", "bNv"},
                                {"mFp", "N8c", "tYc"},
                                {"sBh", "4xL", "qWj"},
                                {"aE2", "V2m", "fXm"},
                                {"Kvt", "g6T", "cLz"},
                                {"uMj", "0qR", "kRs"},
                                {"Dqx", "F9p", "hFt"},
                                {"iZn", "k3Z", "gKm"},
                                {"oTy", "7wJ", "vSx"},
                                {"VhS", "P5t", "nL9"}
                        },
                        "desc",
                        1,
                        Sorters.SELECTION
                )
        );
    }

    private static Stream<Arguments> numbers2dRandomLowLimit() {
        return Stream.of(
                Arguments.of(
                        new long[][]{
                                {37, 14, -8},
                                {-14, 33, -42},
                                {48, -19, 5},
                                {3, 0, -31},
                                {-42, 28, 11},
                                {19, -6, 44},
                                {-8, 17, -25},
                                {25, -33, 9},
                                {-31, 21, -12},
                                {44, 10, 39},
                                {-49, -40, 22},
                                {12, 48, -17},
                                {0, -29, 3},
                                {33, 16, -45},
                                {-27, -11, 36},
                                {41, 25, -4},
                                {-6, 7, -30},
                                {17, -24, 19},
                                {-38, 41, -13},
                                {29, -35, 29},
                                {8, 12, -18},
                                {-19, 37, -6},
                                {46, -14, 41},
                                {-2, 29, -33},
                                {22, -21, 15},
                                {-45, 44, -27},
                                {15, -8, 32},
                                {-33, 19, -46},
                                {39, -38, 4},
                                {-11, 23, -11},
                                {28, -5, 28},
                                {-24, 46, -15},
                                {5, -31, 38},
                                {49, 8, -22},
                                {-16, -43, 16},
                                {31, 34, -9},
                                {-40, -12, 45},
                                {14, 20, -37},
                                {-7, -26, 13},
                                {23, 39, -2},
                                {-29, -17, 25},
                                {36, 6, -44},
                                {-1, -34, 18},
                                {18, 30, -21},
                                {-47, -1, 35},
                                {10, 22, -14},
                                {43, -28, 40},
                                {-22, 15, -39},
                                {6, -45, 7},
                                {-35, 31, -23}
                        },
                        "asc",
                        0,
                        Sorters.SELECTION
                ),
                Arguments.of(
                        new long[][]{
                                {1240, 3842, -3105},
                                {-892, -1957, 2150},
                                {338, 4610, -4612},
                                {-2741, -4289, 189},
                                {3915, 715, -624},
                                {-1580, 2934, 4422},
                                {2874, -3618, -395},
                                {512, 128, 3688},
                                {-4790, -842, 1034},
                                {2261, 4195, -1477},
                                {-302, -2714, 4109},
                                {3547, 1529, -2618},
                                {1793, -4903, 645},
                                {-3844, 3106, 1276},
                                {-915, 642, -4203},
                                {2498, -1385, 781},
                                {-1629, 4821, 3305},
                                {4672, -2260, -2054},
                                {940, 1894, 2816},
                                {-4510, -3491, 1523},
                                {1120, 2478, -3340},
                                {-2910, -619, 1845},
                                {4100, 3964, -720},
                                {-560, -4512, 2930},
                                {2340, 983, -1680},
                                {-4020, -1742, 510},
                                {1650, 4350, -3920},
                                {-1380, 217, 4250},
                                {3480, -3084, -240},
                                {-2210, 1653, 1990},
                                {780, -4096, -4410},
                                {-3560, 2819, 2610},
                                {1920, -534, -1180},
                                {4390, 3427, 340},
                                {-2790, -2548, 3780},
                                {1040, 1176, -2950},
                                {-4680, 4703, 1430},
                                {2610, -1209, -860},
                                {-1190, 591, 4020},
                                {3820, -3825, -3170},
                                {-2460, 2064, 2290},
                                {1570, -4671, -4550},
                                {-3890, 3290, 810},
                                {2940, -148, -1730},
                                {-620, 4012, 3540},
                                {4210, -2936, -2380},
                                {-1840, 1345, 1290},
                                {3170, -3270, -3640},
                                {-4320, 869, 2760},
                                {650, 2615, -1090}
                        },
                        "asc",
                        1,
                        Sorters.SELECTION
                ),
                Arguments.of(
                        new long[][]{
                                {-9, -45, -47},
                                {-34, -72, -12},
                                {-14, -56, -88},
                                {-100, -23, -3},
                                {-60, -8, -65},
                                {-29, -91, -29},
                                {-58, -15, -94},
                                {-82, -50, -18},
                                {-85, -32, -53},
                                {-4, -67, -71},
                                {-9, -45, -9},
                                {-46, -19, -82},
                                {-14, -56, -36},
                                {-100, -79, -61},
                                {-66, -38, -24},
                                {-87, -24, -99},
                                {-27, -95, -15},
                                {-68, -13, -42},
                                {-81, -44, -77},
                                {-53, -88, -5},
                                {-12, -63, -68},
                                {-37, -28, -31},
                                {-74, -51, -90},
                                {-19, -90, -12},
                                {-61, -33, -56},
                                {-43, -7, -21},
                                {-92, -69, -85},
                                {-25, -42, -48},
                                {-56, -16, -7},
                                {-83, -77, -74},
                                {-31, -54, -39},
                                {-64, -10, -96},
                                {-7, -86, -16},
                                {-48, -29, -63},
                                {-76, -61, -27},
                                {-15, -39, -80},
                                {-52, -94, -44},
                                {-88, -22, -100},
                                {-35, -71, -19},
                                {-69, -47, -58},
                                {-21, -83, -33},
                                {-59, -36, -71},
                                {-96, -14, -8},
                                {-40, -68, -51},
                                {-73, -27, -92},
                                {-11, -59, -22},
                                {-49, -92, -66},
                                {-84, -31, -14},
                                {-28, -75, -45},
                                {-62, -18, -29}
                        },
                        "desc",
                        2,
                        Sorters.SELECTION
                ),
                Arguments.of(
                        new long[][]{
                                {111, 142, 168},
                                {175, 37, 93},
                                {101, 189, 27},
                                {116, 64, 190},
                                {94, 11, 11},
                                {90, 173, 177},
                                {164, 95, 105},
                                {93, 28, 56},
                                {141, 156, 184},
                                {182, 82, 121},
                                {33, 198, 78},
                                {68, 49, 45},
                                {130, 121, 161},
                                {82, 7, 24},
                                {117, 164, 146},
                                {69, 73, 61},
                                {71, 134, 135},
                                {15, 58, 98},
                                {8, 18, 47},
                                {155, 191, 192},
                                {194, 106, 119},
                                {67, 44, 22},
                                {41, 179, 171},
                                {153, 67, 128},
                                {151, 151, 36},
                                {24, 23, 88},
                                {139, 88, 14},
                                {76, 162, 163},
                                {187, 31, 52},
                                {49, 115, 129},
                                {112, 76, 71},
                                {166, 194, 195},
                                {38, 52, 83},
                                {145, 138, 29},
                                {61, 14, 157},
                                {190, 169, 43},
                                {84, 91, 118},
                                {127, 40, 66},
                                {19, 127, 142},
                                {173, 64, 97},
                                {55, 183, 181},
                                {134, 29, 31},
                                {92, 102, 104},
                                {179, 55, 68},
                                {46, 147, 150},
                                {121, 8, 17},
                                {77, 173, 138},
                                {162, 86, 59},
                                {28, 119, 113},
                                {108, 34, 74}
                        },
                        "desc",
                        1,
                        Sorters.SELECTION
                )
        );
    }

    private static Stream<Arguments> numbersReverseSorted() {
        return Stream.of(
                Arguments.of(
                        new long[]{
                                49, 48, 46, 44, 42, 40, 38, 36, 33, 31,
                                29, 27, 25, 24, 21, 19, 17, 15, 13, 11,
                                9, 7, 5, 4, 2, 0, -1, -3, -5, -8,
                                -10, -12, -15, -17, -19, -21, -22, -25, -27, -29,
                                -31, -34, -37, -39, -41, -43, -44, -46, -48, -49
                        },
                        "asc",
                        Sorters.HEAP
                ),
                Arguments.of(
                        new long[]{
                                4994, 4931, 4877, 4805, 4712, 4620, 4567, 4475, 4390, 4288,
                                4150, 4041, 3895, 3710, 3540, 3326, 3162, 3015, 2784, 2510,
                                2245, 1982, 1690, 1422, 1180, 945, 693, 412, 219, 84,
                                -35, -214, -489, -769, -926, -1205, -1512, -1840, -2192, -2455,
                                -2808, -3187, -3520, -3864, -4133, -4251, -4306, -4485, -4710, -4928
                        },
                        "asc",
                        Sorters.HEAP
                ),
                Arguments.of(
                        new long[]{
                                -100, -99, -97, -95, -93, -91, -89, -87, -85, -82,
                                -81, -79, -77, -75, -73, -71, -68, -66, -64, -62,
                                -60, -58, -55, -53, -51, -48, -46, -44, -41, -39,
                                -36, -34, -32, -29, -27, -25, -23, -21, -19, -17,
                                -14, -14, -11, -9, -9, -8, -6, -4, -2, -1
                        },
                        "desc",
                        Sorters.HEAP
                ),
                Arguments.of(
                        new long[]{
                                8, 15, 27, 33, 38, 45, 45, 48, 54, 59,
                                64, 67, 69, 71, 74, 78, 82, 86, 90, 93,
                                94, 98, 101, 105, 108, 111, 116, 117, 122, 126,
                                130, 133, 136, 141, 144, 147, 151, 153, 155, 160,
                                164, 168, 171, 175, 178, 182, 185, 189, 194, 198
                        },
                        "desc",
                        Sorters.HEAP
                )
        );
    }
}

