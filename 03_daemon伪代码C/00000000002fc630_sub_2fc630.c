// sub_2fc630 at 0x2fc630, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fc630()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    stack_80 = x1;
    stack_90 = x3;
    x4 = *(void*)(x0 + 16);
    stack_58 = x4;
    x4 = *(void*)(x4);
    x5 = x2 & 0x7f;
    stack_30 = x5;
    x6 = 0x101010101010101;
    x7 = x6 * x5;
    x8 = x4 ^ x7;
    x6 = x8 - x6;
    __asm("eon x4, x4, x7");
    x4 &= x6;
    x4 &= -0x7f7f7f7f7f7f7f80;
    while (true) {
        if (x4 == 0) {
            goto label_2fc768;
        } else {
            stack_38 = x4;
            x2 = *(void*)(x1 + 0x58);
            x6 = stack_58;
            __asm("rbit x7, x4");
            __asm("clz x7, x7");
            __asm("lsr x7, x7, #0x3");
            stack_28 = x7;
            x2 = x7 * x2;
            x2 += 8;
            x8 = x2 + x6;
            w9 = *(void*)(x1 + 0x68);
            if (((w9 >> 2) & 1) != 0) {
                x8 = *(void*)(x6 + x2);
            }
            stack_50 = x8;
            x2 = *(void*)(x1 + 0x30);
            x26 = *(void*)(x2 + 0x18);
            x0 = (*x2)(x3, x8, *(void*)(x26));
            if (((w0 >> 0) & 1) == 0) {
                x6 = stack_38;
                x7 = x6 - 1;
                x4 = x6 & x7;
                x0 = stack_78;
                x1 = stack_80;
                x3 = stack_90;
                x5 = stack_30;
                continue;
            } else {
                break;
            }
        }
    }
    x3 = stack_80;
    w4 = *(void*)(x3 + 0x68);
    if (((w4 >> 0) & 1) != 0) {
        sub_3637a0(*(void*)(x3 + 0x30), stack_50, stack_90);
        x3 = stack_80;
    }
    x1 = *(void*)(x3 + 0x58)[0]; x2 = *(void*)(x3 + 0x58)[1];
    x4 = stack_28;
    x1 = x4 * x1;
    x2 = stack_58;
    x1 += 8;
    x4 = x2 + x1;
    w3 = *(void*)(x3 + 0x68);
    if (((w3 >> 3) & 1) != 0) {
        x4 = *(void*)(x2 + x1);
    }
    x0 = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_2fc768:
    x4 = stack_58;
    x6 = *(void*)(x4);
    x6 &= -0x7f7f7f7f7f7f7f80;
    if (x6 == 0) {
        sub_365030("", 0x35);
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x7 = *(void*)(x1 + 0x58);
        __asm("rbit x6, x6");
        __asm("clz x6, x6");
        stack_48 = x6;
        __asm("lsr x8, x6, #0x3");
        stack_20 = x8;
        x7 = x8 * x7;
        x7 += 8;
        x9 = x7 + x4;
        w10 = *(void*)(x1 + 0x68);
        if (((w10 >> 2) & 1) != 0) {
            sub_363130(*(void*)(x1 + 0x30), x1, x2, x3, x4, x5, x6, x7);
            w1 = *(uint64_t*)0x6e5aa0;
            if (w1 != 0) {
                x3 = stack_40;
                x4 = stack_60;
                x0 = sub_36bbd0(x0, x1, x2, x3, x4, *(void*)(x4 + x3));
                *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x5;
            } else {
                x3 = stack_40;
                x4 = stack_60;
            }
            *(void*)(x4 + x3) = x0;
            x1 = stack_80;
            x3 = stack_90;
            x9 = x0;
        }
        sub_3637a0(*(void*)(x1 + 0x30), x9, x3);
        x3 = stack_80;
        x4 = *(void*)(x3 + 0x58)[0]; x5 = *(void*)(x3 + 0x58)[1];
        x6 = stack_20;
        x4 = x6 * x4;
        x5 = stack_58;
        x4 += 8;
        x6 = x5 + x4;
        w7 = *(void*)(x3 + 0x68);
        if (((w7 >> 3) & 1) != 0) {
            sub_363130(*(void*)(x3 + 0x38), x1, x2, x3, x4, x5);
            w1 = *(uint64_t*)0x6e5aa0;
            if (w1 != 0) {
                x1 = stack_40;
                x2 = stack_60;
                x0 = sub_36bbd0(x0, x1, x2, *(void*)(x2 + x1));
                *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x3;
            } else {
                x1 = stack_40;
                x2 = stack_60;
            }
            *(void*)(x2 + x1) = x0;
            x6 = x0;
        }
        x1 = stack_58;
        x2 = stack_48;
        x1 += ((uint64_t)x2 >> 3);
        x2 = stack_30;
        *(void*)(x1) = w2;
        x1 = stack_78;
        x2 = *(void*)(x1);
        x2 += 1;
        *(void*)(x1) = x2;
        x0 = x6;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

