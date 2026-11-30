// sub_317a70 at 0x317a70, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_317a70()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_317c14:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x27 += 0xad0;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    if (x1 == x2) {
        x0 = 1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 = sub_3178a0();
        if (((w0 >> 0) & 1) != 0) {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x27 += 0xad0;
            x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
            x3 -= x4;
            *(uint64_t*)0x6bbae8 = x3;
            x3 = *(uint64_t*)0x6bbad8;
            while (true) {
                x4 = *(uint64_t*)0x6bbad0;
                if (x3 >= x4) {
                    break;
                } else {
                    x27 += 0xb08;
                    x4 = *(void*)(x27)[0]; x5 = *(void*)(x27)[1];
                    if (x3 >= x5 /* unsigned */) {
                        goto label_317c0c;
                    } else {
                        stack_18 = x3;
                        x0 = *(void*)(x4 + (x3 << 3));
                        sub_339050(x0, 4, 10);
                        x3 = stack_30;
                        w4 = *(void*)(x3 + 0xb0);
                        x5 = x4 | 1;
                        __asm("ubfx x5, x5, #0x0, #0x8");
                        if (w5 == 0x13) {
label_317b50:
                            x3 = *(void*)(x3 + 0x140);
                            while (true) {
                                if (x3 != 0) {
                                    stack_28 = x3;
                                    sub_31d540(*(void*)(x3 + 0x60));
                                    x1 = stack_28;
                                    x3 = *(void*)(x1 + 0x48);
                                    continue;
                                } else {
                                    break;
                                }
                                break;
                            }
                        } else {
                            x5 = x4;
                            if (w5 != 0x14) {
                                x4 -= 0x15;
                                __asm("ubfx x4, x4, #0x0, #0x8");
                                if (w4 <= 4 /* unsigned */) {
                                    x3 = *(void*)(x3 + 0x140);
                                    while (true) {
                                        if (x3 != 0) {
                                            stack_20 = x3;
                                            sub_31d540(*(void*)(x3 + 0x20));
                                            x1 = stack_20;
                                            x3 = *(void*)(x1 + 0x48);
                                            continue;
                                        } else {
                                            break;
                                        }
                                        break;
                                    }
                                }
                            } else {
                                goto label_317b50;
                            }
                        }
                        x4 = stack_18;
                        x3 = x4 + 1;
                        continue;
                    }
                }
            }
            x1 = *(uint64_t*)0x6bbad8;
            x1 = x4 - x1;
            w2 = *(uint64_t*)0x6e55b0;
            if (((w2 >> 0) & 1) == 0) {
                x2 += 0xa9c;
                while (true) {
                    __asm("ldaxr w3, [x2]");
                    x3 += x1;
                    __asm("stlxr w27, w3, [x2]");
                    if (x27 == 0) break;
                }
            } else {
                x2 += 0xa9c;
                __asm("ldaddal w1, w3, [x2]");
                x3 += x1;
            }
            x1 = *(uint64_t*)0x6bbad0;
            *(uint64_t*)0x6bbad8 = x1;
            x0 = 1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
label_317c0c:
    sub_36bea0();
    goto label_317c14;
}

