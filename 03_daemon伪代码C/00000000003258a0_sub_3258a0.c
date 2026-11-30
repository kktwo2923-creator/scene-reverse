// sub_3258a0 at 0x3258a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3258a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    x2 = *(void*)(x0 + 8);
    if (x2 != 0) {
        x1 = *(void*)(x2 + 16);
        if (x1 != 0) {
            sub_325ed0(x2);
            x1 = 1;
            x2 = stack_28;
            *(void*)(x2 + 0x850) = w1;
        } else {
            sub_325e60(x2);
            x2 = stack_28;
        }
        *(void*)(x2 + 8) = xzr;
        x0 = *(void*)(x2 + 16);
        x1 = *(void*)(x0 + 16);
        if (x1 != 0) {
            sub_325ed0();
            x1 = 1;
            x2 = stack_28;
            *(void*)(x2 + 0x850) = w1;
        } else {
            sub_325e60();
            x1 = 1;
            x2 = stack_28;
        }
        *(void*)(x2 + 16) = xzr;
        x0 = x2;
    }
    w2 = *(void*)(x0 + 0x18)[0]; w3 = *(void*)(x0 + 0x18)[1];
    if (w2 != w3) {
        x1 = xzr;
    } else {
        x2 = x0 + 0x830;
        x2 = *(void*)(x2);
label_325a80:
        if (x2 != 0) {
            x3 = x2 + 0x20;
            x4 = x2 + 0x24;
            w3 = *(void*)(x3);
            w4 = *(void*)(x4);
            if (w4 == w3) {
label_325a74:
                x3 = x2 + 0x18;
                x2 = *(void*)(x3);
                goto label_325a80;
            }
        }
        __asm("cset x2, ne");
        x1 = x2 ^ 1;
    }
    if (((w1 >> 0) & 1) == 0) {
        w2 = *(void*)(x0 + 0x18)[0]; w3 = *(void*)(x0 + 0x18)[1];
        x1 = x3 - x2;
        if (w1 != 0) {
            x0 += 0x18;
            sub_31e470();
            x0 = stack_28;
        }
        x27 += 0x9d8;
        x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
        x3 = *(void*)(x0);
        __asm("sbfx x4, x3, #0x1f, #0x1");
        x4 = x3 + ((uint64_t)x4 >> 27);
        __asm("sbfx x5, x4, #0x5, #0x1b");
        x3 -= (x5 << 5);
        if (((w3 >> 31) & 1) != 0) {
label_325a70:
            sub_3331a0();
            goto label_325a74;
        } else {
            __asm("sbfx x4, x4, #0x5, #0x1b");
            x5 = 1;
            __asm("lsl x3, x5, x3");
            if (x2 <= x4 /* unsigned */) {
                sub_36bea0();
                goto label_325a70;
            } else {
                x1 += (x4 << 2);
                w2 = *(uint64_t*)0x6e55b0;
                if (((w2 >> 0) & 1) == 0) {
                    while (true) {
                        __asm("ldaxr w4, [x1]");
                        x2 = x4 | x3;
                        __asm("stlxr w27, w2, [x1]");
                        if (x27 == 0) break;
                    }
                } else {
                    __asm("ldsetal w3, w2, [x1]");
                }
                x1 = 1;
                *(void*)(x0 + 0x850) = w1;
            }
        }
    }
    x1 = *(void*)(x0 + 0x840);
    if (x1 != 0) {
        w2 = *(uint64_t*)0x6e55b0;
        if (((w2 >> 0) & 1) == 0) {
            x2 += 0xa90;
            while (true) {
                __asm("ldaxr x3, [x2]");
                x3 += x1;
                __asm("stlxr w27, x3, [x2]");
                if (x27 == 0) break;
            }
        } else {
            x2 += 0xa90;
            __asm("ldaddal x1, x3, [x2]");
            x3 += x1;
        }
        *(void*)(x0 + 0x840) = xzr;
    }
    x1 = *(void*)(x0 + 0x848);
    if (x1 != 0) {
        w2 = *(uint64_t*)0x6e55b0;
        if (((w2 >> 0) & 1) == 0) {
            x2 += 0xa00;
            while (true) {
                __asm("ldaxr x3, [x2]");
                x3 += x1;
                __asm("stlxr w27, x3, [x2]");
                if (x27 == 0) break;
            }
        } else {
            x2 += 0xa00;
            __asm("ldaddal x1, x3, [x2]");
            x3 += x1;
        }
        *(void*)(x0 + 0x848) = xzr;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

