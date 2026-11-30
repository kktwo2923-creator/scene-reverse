// sub_31a560 at 0x31a560, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31a560()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31a6dc:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_31a6bc:
    x3 = x5 + 1;
    x1 = x2;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x27 += 0x5f0;
    x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
    x0 = xzr;
    while (true) {
        if (x0 >= x4) {
            break;
        } else {
            x5 = *(void*)(x3 + (x0 << 3));
            x27 = *(void*)(x5);
            x5 += 0x90;
            w6 = *(uint64_t*)0x6e65b0;
            if (((w6 >> 0) & 1) == 0) {
                x6 = 10;
                x7 = 4;
                while (true) {
                    __asm("ldaxr w27, [x5]");
                    if (w27 != w6) {
                        break;
                    } else {
                        __asm("stlxr w27, w7, [x5]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x8, eq");
            } else {
                x6 = 10;
                x7 = 4;
                __asm("sxtw x27, w6");
                __asm("casal w27, w7, [x5]");
                __asm("cset x8, eq");
            }
            x0 += 1;
            continue;
        }
        break;
    }
    x2 = *(uint64_t*)0x6ba5f8;
    stack_20 = x2;
    x0 += 0xc60;
    sub_366de0(x0, x2);
    x27 += 0x5f0;
    x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
    x2 = stack_20;
    x5 = x2 - 1;
    x1 = xzr;
    x6 = xzr;
    while (true) {
        if (x1 >= x4) {
            break;
        } else {
            x7 = *(void*)(x3 + (x1 << 3));
            x27 = *(void*)(x7);
            x8 = x7 + 0x90;
            w8 = *(void*)(x8);
            if (w8 != 4) {
label_31a664:
                if (x6 >= x2 /* unsigned */) {
                    goto label_31a6d4;
                } else {
                    w8 = *(uint64_t*)0x6e6aa0;
                    if (w8 != 0) {
                        x8 = *(void*)(x0 + (x6 << 3));
                        sub_36bbd0();
                        *(void*)(x25)[0] = x7; *(void*)(x25)[1] = x8;
                    }
                    *(void*)(x0 + (x6 << 3)) = x7;
                    x6 += 1;
label_31a62c:
                    x1 += 1;
                    continue;
                }
            } else {
                w8 = *(void*)(x7 + 0xb0);
                x8 -= 15;
                __asm("ubfx x8, x8, #0x0, #0x8");
                if (w8 <= 10 /* unsigned */) {
                    if (x5 >= x2 /* unsigned */) {
                        goto label_31a6d0;
                    } else {
                        w8 = *(uint64_t*)0x6e5aa0;
                        if (w8 != 0) {
                            x8 = *(void*)(x0 + (x5 << 3));
                            sub_36bbd0();
                            *(void*)(x25)[0] = x7; *(void*)(x25)[1] = x8;
                        }
                        *(void*)(x0 + (x5 << 3)) = x7;
                        x5 -= 1;
                        goto label_31a62c;
                    }
                } else {
                    goto label_31a664;
                }
            }
        }
        break;
    }
    goto label_31a6bc;
label_31a6d0:
    sub_36bea0();
label_31a6d4:
    sub_36bea0();
    goto label_31a6dc;
}

