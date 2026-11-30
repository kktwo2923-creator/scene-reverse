// sub_320760 at 0x320760, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_320760()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    stack_60 = x1;
    if (x2 == 0) {
        sub_36c7b0();
        x2 = stack_8;
        x0 = stack_58;
        x1 = stack_60;
    }
    stack_30 = x2;
    x3 += 0xe38;
    x3 = *(uint64_t*)0x6e5e38;
    x3 = x2 - x3;
    x4 = 0x989680;
    if (x3 > x4) {
        x0 += 0xe00;
        sub_319d10(x0, x2);
        x0 = stack_58;
        x1 = stack_60;
        x2 = stack_30;
    }
    x27 = *(void*)(x1);
    x3 = *(void*)(x1 + 0x1250);
    if (x3 != 0) {
label_3207f4:
        x3 = *(void*)(x1 + 0x1250);
        w4 = *(uint64_t*)0x6e5aa0;
        if (w4 != 0) {
            sub_36bbc0(x0, x1, x2, x3, *(void*)(x1 + 0x1250));
            *(void*)(x25) = x4;
        }
        *(void*)(x1 + 0x1250) = xzr;
        x0 = *(void*)(x3 + 16);
        stack_40 = x0;
        w3 = *(uint64_t*)0x6bd530;
        if (((w3 >> 0) & 1) != 0) {
            x0 = sub_3596d0();
            x3 = x0;
            x0 = stack_40;
        } else {
            x1 = xzr;
            x3 = xzr;
        }
        stack_28 = x1;
        sub_339050(x0, 4, 1, x3);
        x0 = stack_28;
        if (x0 != 0) {
            sub_35a4b0(stack_38, x0, stack_40, xzr);
            x4 = stack_38;
            w5 = *(void*)(x4 + 0x350);
            if (w5 == 0) {
                x2 = x4 + 0x320;
                *(void*)(x2) = wzr;
            } else {
                x2 = x5 - 1;
                *(void*)(x4 + 0x350) = w2;
            }
            x2 = *(void*)(x4 + 0x108);
            x3 = x2 - 1;
            *(void*)(x4 + 0x108) = w3;
            if (w2 == 1) {
                w2 = *(void*)(x28 + 0xb1);
                if (((w2 >> 0) & 1) != 0) {
                    x2 = -0x522;
                    *(void*)(x28 + 16) = x2;
                }
            }
        }
        x0 = stack_40;
        x1 = stack_30;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 = sub_320510();
        if (((w0 >> 0) & 1) == 0) {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x1 = stack_60;
            x2 = stack_30;
            goto label_3207f4;
        }
    }
}

