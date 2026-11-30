// sub_34cd40 at 0x34cd40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34cd40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34ce38:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_34ce04:
    x0 = 2;
    stack_8 = w0;
    x0 = sp + 0x30;
    stack_10[0] = x0; stack_10[1] = xzr;
    x0 = 8;
    sub_36c890(w0);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x0 = *(void*)(x28 + 0x30);
    x0 = *(void*)(x0 + 0x78);
    stack_30 = x0;
    x0 = xzr;
    while (true) {
        if (x0 >= 0x41) {
            break;
        } else {
            __asm("ubfiz x1, x0, #0x3, #0x20");
            x1 += (x1 << 1);
            x2 += 0x4a0;
            x1 = *(void*)(x2 + x1);
            if (((w1 >> 7) & 1) != 0) {
label_34cdc4:
                x1 = x0 - 1;
                __asm("asr x1, x1, #0x3f");
                x1 = x0 + ((uint64_t)x1 >> 59);
                x1 -= 1;
                __asm("asr x1, x1, #0x5");
                if (x1 >= 2 /* unsigned */) {
                    goto label_34ce30;
                } else {
                    x3 = sp + 0x30;
                    w4 = *(void*)(x3 + (x1 << 2));
                    x5 = x0 - 1;
                    x5 &= 0x1f;
                    x6 = 1;
                    __asm("lsl x5, x6, x5");
                    __asm("bic x4, x4, x5");
                    *(void*)(x3 + (x1 << 2)) = w4;
label_34cd6c:
                    x0 += 1;
                    continue;
                }
            } else {
                if (w0 != 0x17) {
label_34cda4:
                    w3 = *(uint64_t*)0x6e55be;
                    if (((w3 >> 0) & 1) != 0) {
                        goto label_34cd6c;
                    } else {
                        w3 = *(uint64_t*)0x6e55bd;
                        if (((w3 >> 0) & 1) != 0) {
                            goto label_34cd6c;
                        } else {
                            if ((w1 & 6) == 0) {
                                goto label_34cd6c;
                            } else {
                                goto label_34cdc4;
                            }
                        }
                    }
                } else {
                    x3 = *(uint64_t*)0x6e60ec;
                    if (w3 == 0) {
                        goto label_34cdc4;
                    } else {
                        goto label_34cda4;
                    }
                }
            }
        }
        break;
    }
    goto label_34ce04;
label_34ce30:
    sub_36bea0();
    goto label_34ce38;
}

