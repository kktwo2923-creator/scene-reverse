// sub_334d20 at 0x334d20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_334d20()
{
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0x108);
    x2 += 1;
    *(void*)(x1 + 0x108) = w2;
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0xb8);
    if (x28 == x2) {
        x2 = *(void*)(x1 + 0x108);
        if (w2 != 1) {
label_334da0:
            x2 -= 1;
            *(void*)(x1 + 0x108) = w2;
            if (!(/* Ne */ flags)) {
                w1 = *(void*)(x28 + 0xb1);
                if (((w1 >> 0) & 1) != 0) {
                    x1 = -0x522;
                    *(void*)(x28 + 16) = x1;
                }
            }
            x0 = xzr;
            return x0;
        } else {
            x3 = *(void*)(x1 + 0xf0);
            if (w3 != 0) {
                goto label_334da0;
            } else {
                w3 = *(void*)(x1 + 0xf4);
                if (w3 != 0) {
                    goto label_334da0;
                } else {
                    x3 = *(void*)(x1 + 0x100);
                    if (x3 != 0) {
                        goto label_334da0;
                    } else {
                        x3 = *(void*)(x1 + 0x10c);
                        if (w3 == 0) {
                            x2 = x28 + 0x90;
                            w2 = *(void*)(x2);
                            x2 &= -0x1001;
                            if (w2 != 2) {
label_334dec:
                                x2 = *(void*)(x1 + 0x108);
                                x3 = x2 - 1;
                                *(void*)(x1 + 0x108) = w3;
                                if (w2 == 1) {
                                    w1 = *(void*)(x28 + 0xb1);
                                    if (((w1 >> 0) & 1) != 0) {
                                        x1 = -0x522;
                                        *(void*)(x28 + 16) = x1;
                                    }
                                }
                                x0 = xzr;
                                return x0;
                            } else {
                                x2 = *(void*)(x28 + 0x68);
                                if (x2 == 0) {
                                    x2 = *(void*)(x1 + 0x108);
                                    x3 = x2 - 1;
                                    *(void*)(x1 + 0x108) = w3;
                                    if (w2 == 1) {
                                        w1 = *(void*)(x28 + 0xb1);
                                        if (((w1 >> 0) & 1) != 0) {
                                            x1 = -0x522;
                                            *(void*)(x28 + 16) = x1;
                                        }
                                    }
                                    x0 = 1;
                                    return x0;
                                } else {
                                    goto label_334dec;
                                }
                            }
                        } else {
                            goto label_334da0;
                        }
                    }
                }
            }
        }
    } else {
        x2 = *(void*)(x1 + 0x108);
        x3 = x2 - 1;
        *(void*)(x1 + 0x108) = w3;
        if (w2 == 1) {
            w1 = *(void*)(x28 + 0xb1);
            if (((w1 >> 0) & 1) != 0) {
                x1 = -0x522;
                *(void*)(x28 + 16) = x1;
            }
        }
        x0 = xzr;
        return x0;
    }
}

