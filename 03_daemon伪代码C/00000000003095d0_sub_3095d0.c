// sub_3095d0 at 0x3095d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3095d0(int64_t x1, int64_t x2)
{
    x3 = *(uint64_t*)0x6e6be0;
    x1 = x3 ^ x1;
    if (x2 == 0) {
        x0 = x1;
        return x0;
    } else {
        if (x2 < 4 /* unsigned */) {
            w3 = *(void*)(x0);
            x5 = x0 + ((uint64_t)x2 >> 1);
            w5 = *(void*)(x5);
            x3 |= (x5 << 8);
            x5 = x2 - 1;
            w5 = *(void*)(x0 + x5);
            x4 = x3 | (x5 << 16);
            x3 = xzr;
        } else {
            if (/* Eq */ flags) {
                w4 = *(void*)(x0);
                x3 = x4;
            } else {
                if (x2 < 8 /* unsigned */) {
                    x4 = x2 - 4;
                    w3 = *(void*)(x0);
                    w4 = *(void*)(x0 + x4);
                    x0 = x4;
                    x4 = x3;
                    x3 = x0;
                } else {
                    if (/* Eq */ flags) {
                        x3 = *(void*)(x0);
                        x4 = x3;
                    } else {
                        if (x2 <= 16 /* unsigned */) {
                            x3 = x2 - 8;
                            x4 = *(void*)(x0);
                            x3 = *(void*)(x0 + x3);
                        } else {
                            if (x2 <= 0x30 /* unsigned */) {
                                x3 = x2;
                            } else {
                                x3 = x2;
                                x4 = x1;
                                x5 = x4;
                                while (true) {
                                    if (x2 > 0x30 /* unsigned */) {
                                        x27 += 0xbe8;
                                        x6 = *(void*)(x27)[0]; x7 = *(void*)(x27)[1];
                                        x8 = *(uint64_t*)0x6e5bf8;
                                        x9 = *(void*)(x0);
                                        x6 ^= x9;
                                        x9 = *(void*)(x0 + 8)[0]; x10 = *(void*)(x0 + 8)[1];
                                        x9 ^= x5;
                                        x7 ^= x10;
                                        x10 = x9 * x6;
                                        __asm("umulh x6, x9, x6");
                                        x9 = *(void*)(x0 + 0x18)[0]; x11 = *(void*)(x0 + 0x18)[1];
                                        x9 ^= x4;
                                        x8 ^= x11;
                                        x11 = x9 * x7;
                                        __asm("umulh x7, x9, x7");
                                        x9 = *(void*)(x0 + 0x28);
                                        x9 ^= x1;
                                        x12 = x9 * x8;
                                        __asm("umulh x8, x9, x8");
                                        x5 = x10 ^ x6;
                                        x4 = x11 ^ x7;
                                        x1 = x12 ^ x8;
                                        x2 -= 0x30;
                                        x0 += 0x30;
                                        continue;
                                    } else {
                                        break;
                                    }
                                    break;
                                }
                                x4 ^= x1;
                                x1 = x4 ^ x5;
                            }
                            while (true) {
                                if (x2 > 16 /* unsigned */) {
                                    x4 = *(uint64_t*)0x6e5be8;
                                    x5 = *(void*)(x0);
                                    x4 = x5 ^ x4;
                                    x5 = *(void*)(x0 + 8);
                                    x5 = x1 ^ x5;
                                    x6 = x5 * x4;
                                    __asm("umulh x4, x5, x4");
                                    x1 = x6 ^ x4;
                                    x2 -= 16;
                                    x0 += 16;
                                    continue;
                                } else {
                                    break;
                                }
                                break;
                            }
                            x5 = x2 - 16;
                            x6 = x2 - 8;
                            x4 = *(void*)(x0 + x5);
                            x5 = *(void*)(x0 + x6);
                            x2 = x3;
                            x3 = x5;
                        }
                    }
                }
            }
        }
        x5 = 0x1d8e4e27c47d124f;
        x2 = x5 ^ x2;
        x5 = *(uint64_t*)0x6e5be8;
        x4 ^= x5;
        x1 ^= x3;
        x3 = x1 * x4;
        __asm("umulh x1, x1, x4");
        x1 = x3 ^ x1;
        x3 = x1 * x2;
        __asm("umulh x1, x1, x2");
        x0 = x3 ^ x1;
        return x0;
    }
}

