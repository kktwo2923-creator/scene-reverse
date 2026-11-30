// sub_351d20 at 0x351d20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_351d20()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_351f44:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_351ef4:
    x3 += 0xe0;
    *(void*)(x2 + (x1 << 3)) = x3;
label_351f00:
    w2 = *(uint64_t*)0x6e5aa0;
    if (((w2 >> 0) & 1) != 0) {
        x0 += 0xb90;
        sub_362490(x0, x0);
        x0 = stack_70;
    }
    x1 += 0xb90;
    *(uint64_t*)0x6b8b90 = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_80 = x30;
    stack_8 = x29;
    x0 += 0x860;
    x0 = sub_30e0a0();
    stack_70 = x0;
    x1 += 0xe0;
    while (true) {
        if (x1 == 0) {
            break;
        } else {
            w5 = *(void*)(x1 + 0x219);
            if (((w5 >> 0) & 1) == 0) {
                stack_68 = x1;
                x5 = *(void*)(x0)[0]; x6 = *(void*)(x0)[1];
                x6 += 1;
                x2 = *(void*)(x0 + 16);
                if (x2 < x6 /* unsigned */) {
                    x4 += 0x8e0;
                    sub_366eb0(x5, x6, x2, 1);
                    x5 = stack_70;
                    *(void*)(x5 + 16) = x2;
                    w6 = *(uint64_t*)0x6e5aa0;
                    if (w6 != 0) {
                        x0 = sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x5));
                        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x6;
                    }
                    *(void*)(x5) = x0;
                    x6 = x1;
                    x5 = x0;
                    x0 = stack_70;
                    x1 = stack_68;
                }
                *(void*)(x0 + 8) = x6;
                x6 -= 1;
                *(void*)(x5 + (x6 << 3)) = x1;
                x5 = *(uint64_t*)0x6e7ba0;
                x6 = *(void*)(x1 + 0x220);
                if (w5 == w6) {
                    x5 = *(uint64_t*)0x6e7ba8;
                    x6 = *(void*)(x1 + 0x228);
                    if (x5 == x6) {
                        x2 = *(void*)(x1 + 0xd0)[0]; x3 = *(void*)(x1 + 0xd0)[1];
                        x2 = x3 - x2;
                        stack_58 = x2;
                        x0 = sub_30fe40(*(void*)(x1 + 0x118), x2);
                        x2 = stack_68;
                        *(void*)(x2 + 0x220) = w0;
                        w3 = *(uint64_t*)0x6e5aa0;
                        if (w3 != 0) {
                            sub_36bbd0(x0, x1, x2, *(void*)(x2 + 0x228));
                            *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x3;
                        }
                        *(void*)(x2 + 0x228) = x1;
                        x3 = *(void*)(x2 + 0xe0)[0]; x4 = *(void*)(x2 + 0xe0)[1];
                        x1 = x4 - x3;
                        x0 = sub_30fe40(*(void*)(x2 + 0x120), x1);
                        x2 = stack_68;
                        *(void*)(x2 + 0x230) = w0;
                        x3 = stack_58;
                        x4 = stack_60;
                        x3 += x4;
                        w4 = *(uint64_t*)0x6e5aa0;
                        if (w4 != 0) {
                            sub_36bbd0(x0, x1, x2, x3, x4, *(void*)(x2 + 0x238));
                            *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x5;
                        }
                        *(void*)(x2 + 0x238) = x1;
                        w5 = *(uint64_t*)0x6e55b0;
                        if (((w5 >> 0) & 1) == 0) {
                            x5 += 0x9f0;
                            while (true) {
                                __asm("ldaxr x6, [x5]");
                                x6 += x3;
                                __asm("stlxr w27, x6, [x5]");
                                if (x27 == 0) break;
                            }
                        } else {
                            x5 += 0x9f0;
                            __asm("ldaddal x3, x6, [x5]");
                            x6 += x3;
                        }
                        x0 = stack_70;
                        x1 = x2;
                    }
                }
            }
            x1 = *(void*)(x1 + 0x248);
            continue;
        }
        break;
    }
    x2 = *(void*)(x0)[0]; x3 = *(void*)(x0)[1];
    x1 = xzr;
    while (true) {
        if (x1 >= x3) {
            break;
        } else {
            x4 = *(void*)(x2 + (x1 << 3));
            w5 = *(void*)(x4 + 0x218);
            if (w5 == 0) {
                x1 += 1;
                continue;
            } else {
                goto label_351ee4;
            }
            break;
        }
        break;
    }
    goto label_351f00;
label_351ee4:
    *(void*)(x2) = x4;
    x2 = *(void*)(x0)[0]; x3 = *(void*)(x0)[1];
    if (x1 >= x3 /* unsigned */) {
        sub_36bea0();
        goto label_351f44;
    } else {
        goto label_351ef4;
    }
    goto label_351f00;
}

