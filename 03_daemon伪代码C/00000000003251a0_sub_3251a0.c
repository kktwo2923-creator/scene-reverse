// sub_3251a0 at 0x3251a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3251a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    0 = *(uint64_t*)0x6d9ee0;
    __asm("fcmp d0, #0.0");
    if (0 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_48 = x0;
        stack_50 = x1;
        w2 = *(uint64_t*)0x6be530;
        if (((w2 >> 0) & 1) != 0) {
            x0 = sub_3596d0();
            x2 = x1;
            x3 = x0;
            x0 = stack_48;
            x1 = stack_50;
        } else {
            x2 = xzr;
            x3 = xzr;
        }
        if (x2 != 0) {
            stack_28 = x3;
            sub_359ce0(x3, x2);
            x2 = stack_28;
            w3 = *(void*)(x2 + 0x350);
            if (w3 == 0) {
                x3 = x2 + 0x320;
                *(void*)(x3) = wzr;
            } else {
                x3 -= 1;
                *(void*)(x2 + 0x350) = w3;
            }
            x3 = *(void*)(x2 + 0x108);
            x4 = x3 - 1;
            *(void*)(x2 + 0x108) = w4;
            if (w3 == 1) {
                w2 = *(void*)(x28 + 0xb1);
                if (((w2 >> 0) & 1) != 0) {
                    x2 = -0x522;
                    *(void*)(x28 + 16) = x2;
                }
            }
            x0 = stack_48;
            x1 = stack_50;
        }
        while (true) {
label_325284:
            x2 += 0xed0;
            x2 = *(uint64_t*)0x6d9ed0;
            stack_18 = x2;
            x3 += 0x9c8;
            x3 = *(uint64_t*)0x6e79c8;
            x4 = *(uint64_t*)0x6d9ed8;
            x5 = x3 - x4;
            x5 = x0 + x5;
            0 = *(uint64_t*)0x6d9ee0;
            __asm("csel x3, x5, x0, hi");
            __asm("ucvtf d1, x3");
            __asm("fmul d0, d0, d1");
            __asm("fcvtzs x3, d0");
            x3 -= x1;
            stack_20 = x3;
        }
label_32532c:
        __asm("fmov d0, xzr");
        *(uint64_t*)0x6d9ee0 = 0;
label_325338:
        w2 = *(uint64_t*)0x6be530;
        if (((w2 >> 0) & 1) != 0) {
            sub_3596d0();
        } else {
            x1 = xzr;
            x0 = xzr;
        }
        if (x1 != 0) {
            sub_359e50(x0);
            x2 = stack_30;
            w3 = *(void*)(x2 + 0x350);
            if (w3 == 0) {
                x0 = x2 + 0x320;
                *(void*)(x0) = wzr;
            } else {
                x0 = x3 - 1;
                *(void*)(x2 + 0x350) = w0;
            }
            x0 = *(void*)(x2 + 0x108);
            x1 = x0 - 1;
            *(void*)(x2 + 0x108) = w1;
            if (w0 == 1) {
                w0 = *(void*)(x28 + 0xb1);
                if (((w0 >> 0) & 1) != 0) {
                    x0 = -0x522;
                    *(void*)(x28 + 16) = x0;
                }
            }
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_32527c:
    x0 = stack_48;
    x1 = stack_50;
    goto label_325284;
label_3252dc:
    x0 = stack_48;
    x1 = stack_50;
    x2 = x3;
    x3 = stack_20;
    while (true) {
        x4 += 0xec8;
        x4 = *(uint64_t*)0x6d9ec8;
        x4 -= x2;
        if (x4 >= x3) {
            break;
        } else {
            x0 = sub_323c20();
            xzr = x0 + 1;
            if (xzr == 0) {
                goto label_32532c;
            } else {
                x2 += 0xed0;
                x2 = *(uint64_t*)0x6d9ed0;
                x3 = stack_18;
                if (x2 == x3) {
                    goto label_3252dc;
                } else {
                    goto label_325328;
                }
            }
            break;
        }
        break;
    }
    goto label_325338;
label_325328:
    goto label_32527c;
}

