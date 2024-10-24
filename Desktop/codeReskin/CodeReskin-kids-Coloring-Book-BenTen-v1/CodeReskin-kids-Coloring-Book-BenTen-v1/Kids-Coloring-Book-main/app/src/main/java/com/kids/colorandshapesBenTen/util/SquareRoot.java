package com.kids.colorandshapesBenTen.util;

import androidx.recyclerview.widget.ItemTouchHelper;

public class SquareRoot {
    static final int[] table = {0, 16, 22, 27, 32, 35, 39, 42, 45, 48, 50, 53, 55, 57, 59, 61, 64, 65, 67, 69, 71, 73, 75, 76, 78, 80, 81, 83, 84, 86, 87, 89, 90, 91, 93, 94, 96, 97, 98, 99, 101, 102, 103, 104, 106, 107, 108, 109, 110, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 128, 128, 129, 130, 131, 132, 133, 134, 135, 136, 137, 138, 139, 140, 141, 142, 143, 144, 144, 145, 146, 147, 148, 149, 150, 150, 151, 152, 153, 154, 155, 155, 156, 157, 158, 159, 160, 160, 161, 162, 163, 163, 164, 165, 166, 167, 167, 168, 169, 170, 170, 171, 172, 173, 173, 174, 175, 176, 176, 177, 178, 178, 179, 180, 181, 181, 182, 183, 183, 184, 185, 185, 186, 187, 187, 188, 189, 189, 190, 191, 192, 192, 193, 193, 194, 195, 195, 196, 197, 197, 198, 199, 199, 200, 201, 201, 202, 203, 203, 204, 204, 205, 206, 206, 207, 208, 208, 209, 209, 210, 211, 211, 212, 212, 213, 214, 214, 215, 215, 216, 217, 217, 218, 218, 219, 219, 220, 221, 221, 222, 222, 223, 224, 224, 225, 225, 226, 226, 227, 227, 228, 229, 229, 230, 230, 231, 231, 232, 232, 233, 234, 234, 235, 235, 236, 236, 237, 237, 238, 238, 239, 240, 240, 241, 241, 242, 242, 243, 243, 244, 244, 245, 245, 246, 246, 247, 247, 248, 248, 249, 249, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 251, 251, 252, 252, 253, 253, 254, 254, 255};

    private static int adjustment(int i, int i2) {
        int i3 = i2 * i2;
        int i4 = i3 - i;
        if (i4 < 0) {
            i4 = -i4;
        }
        int i5 = i2 << 1;
        int i6 = ((i - i3) + i5) - 1;
        if (i6 < 0) {
            i6 = -i6;
        }
        int i7 = ((i3 + i5) + 1) - i;
        return i4 > i6 ? i6 > i7 ? i2 + 1 : i2 - 1 : i4 > i7 ? i2 + 1 : i2;
    }

    static int sqrt(int i) {
        int i2;
        int i3;
        int i4;
        if (i >= 65536) {
            if (i >= 16777216) {
                if (i >= 268435456) {
                    if (i >= 1073741824) {
                        i4 = table[i >> 24] << 8;
                    } else {
                        i4 = table[i >> 22] << 7;
                    }
                } else if (i >= 67108864) {
                    i4 = table[i >> 20] << 6;
                } else {
                    i4 = table[i >> 18] << 5;
                }
                int i5 = ((i4 + 1) + (i / i4)) >> 1;
                int i6 = ((i5 + 1) + (i / i5)) >> 1;
                return i6 * i6 > i ? i6 - 1 : i6;
            }
            if (i >= 1048576) {
                if (i >= 4194304) {
                    i3 = table[i >> 16] << 4;
                } else {
                    i3 = table[i >> 14] << 3;
                }
            } else if (i >= 262144) {
                i3 = table[i >> 12] << 2;
            } else {
                i3 = table[i >> 10] << 1;
            }
            int i7 = ((i3 + 1) + (i / i3)) >> 1;
            return i7 * i7 > i ? i7 - 1 : i7;
        } else if (i >= 256) {
            if (i >= 4096) {
                if (i >= 16384) {
                    i2 = table[i >> 8];
                } else {
                    i2 = table[i >> 6] >> 1;
                }
            } else if (i >= 1024) {
                i2 = table[i >> 4] >> 2;
            } else {
                i2 = table[i >> 2] >> 3;
            }
            int i8 = i2 + 1;
            return i8 * i8 > i ? i8 - 1 : i8;
        } else if (i >= 0) {
            return table[i] >> 4;
        } else {
            illegalArgument();
            return -1;
        }
    }

    static int accurateSqrt(int i) {
        int i2;
        int i3;
        int i4;
        if (i >= 65536) {
            if (i >= 16777216) {
                if (i >= 268435456) {
                    if (i >= 1073741824) {
                        i4 = table[i >> 24] << 8;
                    } else {
                        i4 = table[i >> 22] << 7;
                    }
                } else if (i >= 67108864) {
                    i4 = table[i >> 20] << 6;
                } else {
                    i4 = table[i >> 18] << 5;
                }
                int i5 = ((i4 + 1) + (i / i4)) >> 1;
                return adjustment(i, ((i5 + 1) + (i / i5)) >> 1);
            }
            if (i >= 1048576) {
                if (i >= 4194304) {
                    i3 = table[i >> 16] << 4;
                } else {
                    i3 = table[i >> 14] << 3;
                }
            } else if (i >= 262144) {
                i3 = table[i >> 12] << 2;
            } else {
                i3 = table[i >> 10] << 1;
            }
            return adjustment(i, ((i3 + 1) + (i / i3)) >> 1);
        } else if (i >= 256) {
            if (i >= 4096) {
                if (i >= 16384) {
                    i2 = table[i >> 8];
                } else {
                    i2 = table[i >> 6] >> 1;
                }
            } else if (i >= 1024) {
                i2 = table[i >> 4] >> 2;
            } else {
                i2 = table[i >> 2] >> 3;
            }
            return adjustment(i, i2 + 1);
        } else if (i >= 0) {
            return adjustment(i, table[i] >> 4);
        } else {
            illegalArgument();
            return -1;
        }
    }

    public static int fastSqrt(int i) {
        if (i >= 65536) {
            if (i >= 16777216) {
                if (i >= 268435456) {
                    if (i >= 1073741824) {
                        return table[i >> 24] << 8;
                    }
                    return table[i >> 22] << 7;
                } else if (i >= 67108864) {
                    return table[i >> 20] << 6;
                } else {
                    return table[i >> 18] << 5;
                }
            } else if (i >= 1048576) {
                if (i >= 4194304) {
                    return table[i >> 16] << 4;
                }
                return table[i >> 14] << 3;
            } else if (i >= 262144) {
                return table[i >> 12] << 2;
            } else {
                return table[i >> 10] << 1;
            }
        } else if (i >= 256) {
            if (i >= 4096) {
                if (i >= 16384) {
                    return table[i >> 8];
                }
                return table[i >> 6] >> 1;
            } else if (i >= 1024) {
                return table[i >> 4] >> 2;
            } else {
                return table[i >> 2] >> 3;
            }
        } else if (i >= 0) {
            return table[i] >> 4;
        } else {
            illegalArgument();
            return -1;
        }
    }

    private static void illegalArgument() {
        throw new IllegalArgumentException("Attemt to take the square root of negative number");
    }
}
