// sub_322400 at 0x322400, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_322400()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_322550:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_322430:
    x2 = x0 & 0x5555555555555555;
    x3 = 0x5555555555555555;
    x2 = x3 + x2;
    x2 |= x0;
    x2 |= 0x5555555555555555;
    __asm("mvn x2, x2");
label_322514:
    x1 -= 1;
    __asm("lsr x3, x2, x1");
    __asm("csel x1, x3, xzr, lo");
    x1 = x2 - x1;
    x1 |= x2;
    __asm("mvn x0, x1");
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    if (x1 > 4 /* unsigned */) {
        if (x1 > 16 /* unsigned */) {
            if (x1 != 0x20) {
                if (x1 != 0x40) {
label_32253c:
                    sub_365130("", 11);
                    goto label_322550;
                } else {
                    x3 = x0 & 0x7fffffffffffffff;
                    x4 = 0x7fffffffffffffff;
                    x3 += x4;
                    x3 |= x0;
                    x3 |= 0x7fffffffffffffff;
                    __asm("mvn x2, x3");
                    goto label_322514;
                }
            } else {
                x3 = x0 & 0x7fffffff7fffffff;
                x4 = 0x7fffffff7fffffff;
                x3 += x4;
                x3 |= x0;
                x3 |= 0x7fffffff7fffffff;
                __asm("mvn x2, x3");
                goto label_322514;
            }
        } else {
            if (x1 != 8) {
                if (x1 != 16) {
                    goto label_32253c;
                } else {
                    x3 = x0 & 0x7fff7fff7fff7fff;
                    x4 = 0x7fff7fff7fff7fff;
                    x3 += x4;
                    x3 |= x0;
                    x3 |= 0x7fff7fff7fff7fff;
                    __asm("mvn x2, x3");
                    goto label_322514;
                }
            } else {
                x3 = x0 & 0x7f7f7f7f7f7f7f7f;
                x4 = 0x7f7f7f7f7f7f7f7f;
                x3 = x4 + x3;
                x3 |= x0;
                x3 |= 0x7f7f7f7f7f7f7f7f;
                __asm("mvn x2, x3");
                goto label_322514;
            }
        }
    } else {
        if (x1 == 1) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            if (x1 != 2) {
                if (x1 != 4) {
                    goto label_32253c;
                } else {
                    x3 = x0 & 0x7777777777777777;
                    x4 = 0x7777777777777777;
                    x3 += x4;
                    x3 |= x0;
                    x3 |= 0x7777777777777777;
                    __asm("mvn x2, x3");
                    goto label_322514;
                }
            } else {
                goto label_322430;
            }
        }
    }
}

