// sub_345240 at 0x345240, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_345240()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3453e4:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_345318:
    x4 += (x7 << 2);
    __asm("mvn x5, x6");
    w6 = *(uint64_t*)0x6e65b0;
    if (((w6 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr w7, [x4]");
            x6 = x7 & x5;
            __asm("stlxr w27, w6, [x4]");
            if (x27 == 0) break;
        }
    } else {
        __asm("mvn x27, x5");
        __asm("ldclral w27, w6, [x4]");
    }
    x4 = *(void*)(x3 + 8);
    *(uint64_t*)0x6be5e8 = x4;
    w4 = *(uint64_t*)0x6e65b0;
    if (((w4 >> 0) & 1) == 0) {
        x4 = -1;
        x5 += 0x5f0;
        while (true) {
            __asm("ldaxr w6, [x5]");
            x6 += x4;
            __asm("stlxr w27, w6, [x5]");
            if (x27 == 0) break;
        }
    } else {
        x4 = -1;
        x5 += 0x5f0;
        __asm("ldaddal w4, w6, [x5]");
        x6 += x4;
    }
    stack_28 = x0;
    x4 = 0x1238;
    x3 += x4;
    sub_31a350(x3, 4, x0);
    x3 = stack_30;
    x0 = stack_28;
label_3453bc:
    x1 = x0;
    x0 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x3 = *(uint64_t*)0x6be5e8;
    if (x3 != 0) {
        stack_30 = x3;
        if (x0 == 0) {
            sub_36c7b0();
            x0 = stack_8;
            x3 = stack_30;
        }
        x27 += 0x710;
        x4 = *(void*)(x27)[0]; x5 = *(void*)(x27)[1];
        x6 = *(void*)(x3);
        __asm("sbfx x7, x6, #0x1f, #0x1");
        x7 = x6 + ((uint64_t)x7 >> 27);
        __asm("sbfx x8, x7, #0x5, #0x1b");
        x6 -= (x8 << 5);
        if (((w6 >> 31) & 1) != 0) {
label_3453dc:
            sub_3331a0();
            goto label_3453e4;
        } else {
            __asm("sbfx x7, x7, #0x5, #0x1b");
            x8 = 1;
            __asm("lsl x6, x8, x6");
            if (x5 <= x7 /* unsigned */) {
label_3453d8:
                sub_36bea0();
                goto label_3453dc;
            } else {
                x4 += (x7 << 2);
                w5 = *(uint64_t*)0x6e65b0;
                if (((w5 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr w7, [x4]");
                        x5 = x7 | x6;
                        __asm("stlxr w27, w5, [x4]");
                        if (x27 == 0) break;
                    }
                } else {
                    __asm("ldsetal w6, w5, [x4]");
                }
                x27 += 0x6f0;
                x4 = *(void*)(x27)[0]; x5 = *(void*)(x27)[1];
                x6 = *(void*)(x3);
                __asm("sbfx x7, x6, #0x1f, #0x1");
                x7 = x6 + ((uint64_t)x7 >> 27);
                __asm("sbfx x9, x7, #0x5, #0x1b");
                x6 -= (x9 << 5);
                if (((w6 >> 31) & 1) != 0) {
label_3453d4:
                    sub_3331a0();
                    goto label_3453d8;
                } else {
                    __asm("sbfx x7, x7, #0x5, #0x1b");
                    __asm("lsl x6, x8, x6");
                    if (x5 <= x7 /* unsigned */) {
                        sub_36bea0();
                        goto label_3453d4;
                    } else {
                        goto label_345318;
                    }
                }
            }
        }
    }
    goto label_3453bc;
}

