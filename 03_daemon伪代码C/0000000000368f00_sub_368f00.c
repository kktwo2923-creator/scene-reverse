// sub_368f00 at 0x368f00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_368f00()
{
    0 ^= 0;
    __asm("mov v30.d[0], x1");
    __asm("mov v30.d[1], x2");
    x4 += 0xfa0;
    __asm("ld1 {v0.16b}, [x4], #0x10");
    __asm("aese v0.16b, v30.16b");
    __asm("aesmc v0.16b, v0.16b");
    if (x2 < 16 /* unsigned */) {
        if (x2 == 0) {
            __asm("mov x0, v0.d[0]");
            return x0;
        } else {
            0 ^= 0;
            if (((w2 >> 3) & 1) != 0) {
                __asm("ld1 {v2.d}[0], [x0], #0x8");
            }
            if (((w2 >> 2) & 1) != 0) {
                __asm("ld1 {v2.s}[2], [x0], #0x4");
            }
            if (((w2 >> 1) & 1) != 0) {
                __asm("ld1 {v2.h}[6], [x0], #0x2");
            }
            if (((w2 >> 0) & 1) != 0) {
                __asm("ld1 {v2.b}[14], [x0]");
            }
label_368f70:
            __asm("aese v2.16b, v0.16b");
            __asm("aesmc v2.16b, v2.16b");
            __asm("aese v2.16b, v0.16b");
            __asm("aesmc v2.16b, v2.16b");
            __asm("aese v2.16b, v0.16b");
            __asm("aesmc v2.16b, v2.16b");
            __asm("mov x0, v2.d[0]");
            return x0;
        }
    } else {
        if (/* Eq */ flags) {
            __asm("ld1 {v2.16b}, [x0]");
            goto label_368f70;
        } else {
            if (x2 <= 0x20 /* unsigned */) {
                __asm("ld1 {v1.16b}, [x4]");
                __asm("aese v1.16b, v30.16b");
                __asm("aesmc v1.16b, v1.16b");
                x10 = x2 - 16;
                __asm("ld1 {v2.16b}, [x0], x10");
                __asm("ld1 {v3.16b}, [x0]");
                __asm("aese v2.16b, v0.16b");
                __asm("aesmc v2.16b, v2.16b");
                __asm("aese v3.16b, v1.16b");
                __asm("aesmc v3.16b, v3.16b");
                __asm("aese v2.16b, v0.16b");
                __asm("aesmc v2.16b, v2.16b");
                __asm("aese v3.16b, v1.16b");
                __asm("aesmc v3.16b, v3.16b");
                __asm("aese v2.16b, v0.16b");
                __asm("aese v3.16b, v1.16b");
                0 ^= 0;
                __asm("mov x0, v2.d[0]");
                return x0;
            } else {
                if (x2 <= 0x40 /* unsigned */) {
                    __asm("ld1 {v1.16b, v2.16b, v3.16b}, [x4]");
                    __asm("aese v1.16b, v30.16b");
                    __asm("aesmc v1.16b, v1.16b");
                    __asm("aese v2.16b, v30.16b");
                    __asm("aesmc v2.16b, v2.16b");
                    __asm("aese v3.16b, v30.16b");
                    __asm("aesmc v3.16b, v3.16b");
                    x10 = x2 - 0x20;
                    __asm("ld1 {v4.16b, v5.16b}, [x0], x10");
                    __asm("ld1 {v6.16b, v7.16b}, [x0]");
                    __asm("aese v4.16b, v0.16b");
                    __asm("aesmc v4.16b, v4.16b");
                    __asm("aese v5.16b, v1.16b");
                    __asm("aesmc v5.16b, v5.16b");
                    __asm("aese v6.16b, v2.16b");
                    __asm("aesmc v6.16b, v6.16b");
                    __asm("aese v7.16b, v3.16b");
                    __asm("aesmc v7.16b, v7.16b");
                    __asm("aese v4.16b, v0.16b");
                    __asm("aesmc v4.16b, v4.16b");
                    __asm("aese v5.16b, v1.16b");
                    __asm("aesmc v5.16b, v5.16b");
                    __asm("aese v6.16b, v2.16b");
                    __asm("aesmc v6.16b, v6.16b");
                    __asm("aese v7.16b, v3.16b");
                    __asm("aesmc v7.16b, v7.16b");
                    __asm("aese v4.16b, v0.16b");
                    __asm("aese v5.16b, v1.16b");
                    __asm("aese v6.16b, v2.16b");
                    __asm("aese v7.16b, v3.16b");
                    0 ^= 0;
                    0 ^= 0;
                    0 ^= 0;
                    __asm("mov x0, v4.d[0]");
                    return x0;
                } else {
                    if (x2 <= 0x80 /* unsigned */) {
                        __asm("ld1 {v1.16b, v2.16b, v3.16b, v4.16b}, [x4], #0x40");
                        __asm("ld1 {v5.16b, v6.16b, v7.16b}, [x4]");
                        __asm("aese v1.16b, v30.16b");
                        __asm("aesmc v1.16b, v1.16b");
                        __asm("aese v2.16b, v30.16b");
                        __asm("aesmc v2.16b, v2.16b");
                        __asm("aese v3.16b, v30.16b");
                        __asm("aesmc v3.16b, v3.16b");
                        __asm("aese v4.16b, v30.16b");
                        __asm("aesmc v4.16b, v4.16b");
                        __asm("aese v5.16b, v30.16b");
                        __asm("aesmc v5.16b, v5.16b");
                        __asm("aese v6.16b, v30.16b");
                        __asm("aesmc v6.16b, v6.16b");
                        __asm("aese v7.16b, v30.16b");
                        __asm("aesmc v7.16b, v7.16b");
                        x10 = x2 - 0x40;
                        __asm("ld1 {v8.16b, v9.16b, v10.16b, v11.16b}, [x0], x10");
                        __asm("ld1 {v12.16b, v13.16b, v14.16b, v15.16b}, [x0]");
                        __asm("aese v8.16b, v0.16b");
                        __asm("aesmc v8.16b, v8.16b");
                        __asm("aese v9.16b, v1.16b");
                        __asm("aesmc v9.16b, v9.16b");
                        __asm("aese v10.16b, v2.16b");
                        __asm("aesmc v10.16b, v10.16b");
                        __asm("aese v11.16b, v3.16b");
                        __asm("aesmc v11.16b, v11.16b");
                        __asm("aese v12.16b, v4.16b");
                        __asm("aesmc v12.16b, v12.16b");
                        __asm("aese v13.16b, v5.16b");
                        __asm("aesmc v13.16b, v13.16b");
                        __asm("aese v14.16b, v6.16b");
                        __asm("aesmc v14.16b, v14.16b");
                        __asm("aese v15.16b, v7.16b");
                        __asm("aesmc v15.16b, v15.16b");
                        __asm("aese v8.16b, v0.16b");
                        __asm("aesmc v8.16b, v8.16b");
                        __asm("aese v9.16b, v1.16b");
                        __asm("aesmc v9.16b, v9.16b");
                        __asm("aese v10.16b, v2.16b");
                        __asm("aesmc v10.16b, v10.16b");
                        __asm("aese v11.16b, v3.16b");
                        __asm("aesmc v11.16b, v11.16b");
                        __asm("aese v12.16b, v4.16b");
                        __asm("aesmc v12.16b, v12.16b");
                        __asm("aese v13.16b, v5.16b");
                        __asm("aesmc v13.16b, v13.16b");
                        __asm("aese v14.16b, v6.16b");
                        __asm("aesmc v14.16b, v14.16b");
                        __asm("aese v15.16b, v7.16b");
                        __asm("aesmc v15.16b, v15.16b");
                        __asm("aese v8.16b, v0.16b");
                        __asm("aese v9.16b, v1.16b");
                        __asm("aese v10.16b, v2.16b");
                        __asm("aese v11.16b, v3.16b");
                        __asm("aese v12.16b, v4.16b");
                        __asm("aese v13.16b, v5.16b");
                        __asm("aese v14.16b, v6.16b");
                        __asm("aese v15.16b, v7.16b");
                        0 ^= 0;
                        0 ^= 0;
                        0 ^= 0;
                        0 ^= 0;
                        0 ^= 0;
                        0 ^= 0;
                        0 ^= 0;
                        __asm("mov x0, v8.d[0]");
                        return x0;
                    } else {
                        __asm("prfm pldl1keep, [x0]");
                        __asm("ld1 {v1.16b, v2.16b, v3.16b, v4.16b}, [x4], #0x40");
                        __asm("ld1 {v5.16b, v6.16b, v7.16b}, [x4]");
                        __asm("aese v1.16b, v30.16b");
                        __asm("aesmc v1.16b, v1.16b");
                        __asm("aese v2.16b, v30.16b");
                        __asm("aesmc v2.16b, v2.16b");
                        __asm("aese v3.16b, v30.16b");
                        __asm("aesmc v3.16b, v3.16b");
                        __asm("aese v4.16b, v30.16b");
                        __asm("aesmc v4.16b, v4.16b");
                        __asm("aese v5.16b, v30.16b");
                        __asm("aesmc v5.16b, v5.16b");
                        __asm("aese v6.16b, v30.16b");
                        __asm("aesmc v6.16b, v6.16b");
                        __asm("aese v7.16b, v30.16b");
                        __asm("aesmc v7.16b, v7.16b");
                        x10 = x2 + x0;
                        x10 -= 0x80;
                        __asm("ld1 {v8.16b, v9.16b, v10.16b, v11.16b}, [x10], #0x40");
                        __asm("ld1 {v12.16b, v13.16b, v14.16b, v15.16b}, [x10]");
                        x2 -= 1;
                        __asm("lsr x2, x2, #0x7");
                        while (true) {
                            __asm("aese v0.16b, v8.16b");
                            __asm("aesmc v0.16b, v0.16b");
                            __asm("aese v1.16b, v9.16b");
                            __asm("aesmc v1.16b, v1.16b");
                            __asm("aese v2.16b, v10.16b");
                            __asm("aesmc v2.16b, v2.16b");
                            __asm("aese v3.16b, v11.16b");
                            __asm("aesmc v3.16b, v3.16b");
                            __asm("aese v4.16b, v12.16b");
                            __asm("aesmc v4.16b, v4.16b");
                            __asm("aese v5.16b, v13.16b");
                            __asm("aesmc v5.16b, v5.16b");
                            __asm("aese v6.16b, v14.16b");
                            __asm("aesmc v6.16b, v6.16b");
                            __asm("aese v7.16b, v15.16b");
                            __asm("aesmc v7.16b, v7.16b");
                            __asm("ld1 {v8.16b, v9.16b, v10.16b, v11.16b}, [x0], #0x40");
                            __asm("aese v0.16b, v8.16b");
                            __asm("aesmc v0.16b, v0.16b");
                            __asm("aese v1.16b, v9.16b");
                            __asm("aesmc v1.16b, v1.16b");
                            __asm("aese v2.16b, v10.16b");
                            __asm("aesmc v2.16b, v2.16b");
                            __asm("aese v3.16b, v11.16b");
                            __asm("aesmc v3.16b, v3.16b");
                            __asm("ld1 {v12.16b, v13.16b, v14.16b, v15.16b}, [x0], #0x40");
                            __asm("aese v4.16b, v12.16b");
                            __asm("aesmc v4.16b, v4.16b");
                            __asm("aese v5.16b, v13.16b");
                            __asm("aesmc v5.16b, v5.16b");
                            __asm("aese v6.16b, v14.16b");
                            __asm("aesmc v6.16b, v6.16b");
                            __asm("aese v7.16b, v15.16b");
                            __asm("aesmc v7.16b, v7.16b");
                            x2 -= 1;
                            if (x2 == 0) break;
                        }
                        __asm("aese v0.16b, v8.16b");
                        __asm("aesmc v0.16b, v0.16b");
                        __asm("aese v1.16b, v9.16b");
                        __asm("aesmc v1.16b, v1.16b");
                        __asm("aese v2.16b, v10.16b");
                        __asm("aesmc v2.16b, v2.16b");
                        __asm("aese v3.16b, v11.16b");
                        __asm("aesmc v3.16b, v3.16b");
                        __asm("aese v4.16b, v12.16b");
                        __asm("aesmc v4.16b, v4.16b");
                        __asm("aese v5.16b, v13.16b");
                        __asm("aesmc v5.16b, v5.16b");
                        __asm("aese v6.16b, v14.16b");
                        __asm("aesmc v6.16b, v6.16b");
                        __asm("aese v7.16b, v15.16b");
                        __asm("aesmc v7.16b, v7.16b");
                        __asm("aese v0.16b, v8.16b");
                        __asm("aesmc v0.16b, v0.16b");
                        __asm("aese v1.16b, v9.16b");
                        __asm("aesmc v1.16b, v1.16b");
                        __asm("aese v2.16b, v10.16b");
                        __asm("aesmc v2.16b, v2.16b");
                        __asm("aese v3.16b, v11.16b");
                        __asm("aesmc v3.16b, v3.16b");
                        __asm("aese v4.16b, v12.16b");
                        __asm("aesmc v4.16b, v4.16b");
                        __asm("aese v5.16b, v13.16b");
                        __asm("aesmc v5.16b, v5.16b");
                        __asm("aese v6.16b, v14.16b");
                        __asm("aesmc v6.16b, v6.16b");
                        __asm("aese v7.16b, v15.16b");
                        __asm("aesmc v7.16b, v7.16b");
                        __asm("aese v0.16b, v8.16b");
                        __asm("aese v1.16b, v9.16b");
                        __asm("aese v2.16b, v10.16b");
                        __asm("aese v3.16b, v11.16b");
                        __asm("aese v4.16b, v12.16b");
                        __asm("aese v5.16b, v13.16b");
                        __asm("aese v6.16b, v14.16b");
                        __asm("aese v7.16b, v15.16b");
                        0 ^= 0;
                        0 ^= 0;
                        0 ^= 0;
                        0 ^= 0;
                        0 ^= 0;
                        0 ^= 0;
                        0 ^= 0;
                        __asm("mov x0, v0.d[0]");
                        return x0;
                    }
                }
            }
        }
    }
}

