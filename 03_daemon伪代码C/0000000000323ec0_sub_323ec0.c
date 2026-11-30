// sub_323ec0 at 0x323ec0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_323ec0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_324020:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    while (true) {
label_323ef8:
        x2 += 0xbb4;
        w3 = *(uint64_t*)0x6b9bb4;
        if (((w3 >> 31) & 1) != 0) {
            goto label_323f58;
        } else {
            x4 = x3 + 1;
            w5 = *(uint64_t*)0x6e55b0;
            if (((w5 >> 0) & 1) == 0) {
                while (true) {
                    __asm("ldaxr w27, [x2]");
                    if (w27 != w3) {
                        break;
                    } else {
                        __asm("stlxr w27, w4, [x2]");
                        if (x27 == 0) break;
                        continue;
                    }
                    break;
                }
                __asm("cset x5, eq");
            } else {
                __asm("sxtw x27, w3");
                __asm("casal w27, w4, [x2]");
                __asm("cset x5, eq");
            }
            if (((w5 >> 0) & 1) == 0) {
                continue;
            } else {
                goto label_323f4c;
            }
            break;
        }
        break;
    }
label_323f60:
    stack_38 = x0;
    stack_18 = w2;
    __asm("cset x2, eq");
    stack_1c = w2;
    if (((w3 >> 31) & 1) != 0) {
        while (true) {
label_323fdc:
            x27 = *(void*)(x0);
            x1 = x0 + 0x58;
            w1 = *(void*)(x1);
            w2 = stack_18;
            if (w1 == w2) {
                break;
            } else {
                x2 += 3;
                if (w1 != w2) {
                    sub_36ccf0();
                    x0 = stack_38;
                    continue;
                } else {
                    break;
                }
                break;
            }
            break;
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 = sub_323b40(sp + 0x18, x0);
        stack_20 = x0;
        if (((w1 >> 0) & 1) != 0) {
            sub_324040(sp + 0x20, xzr);
            x0 += 0xbb4;
            sub_323760(x0, stack_18, stack_1c);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x0 += 0xbb4;
            sub_323760(x0, stack_18, stack_1c);
            x0 = stack_38;
            goto label_323fdc;
        }
    }
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x2 + 0x108);
    if (w3 == 0) {
        x3 = *(void*)(x2 + 0xf0);
        if (w3 == 0) {
            x2 = *(void*)(x2);
            if (x28 != x2) {
                sub_365130("e rate has increased./sys/class/graphics/fb0/measured_fpsSetGpuMaxFreq Unsupported processor!SetGpuMinFreq Unsupported p...", 0x22);
                goto label_324020;
            }
        }
    }
    goto label_323ef8;
label_323f4c:
    w2 = *(uint64_t*)0x6d8ea0;
    goto label_323f60;
label_323f58:
    w2 = *(uint64_t*)0x6d8ea0;
    goto label_323f60;
}

