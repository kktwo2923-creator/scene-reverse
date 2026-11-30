// sub_32efe0 at 0x32efe0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32efe0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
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
    stack_80 = x5;
    sub_32dd30(x5, xzr, x2, x3, x4, 1);
    x0 = sub_32dcc0();
    stack_40 = x0;
    x0 += 0x7b8;
    sub_30b8d0();
    x6 = stack_80;
    if (x6 != 2) {
        x1 = stack_60;
        x2 = stack_58;
label_32f084:
        if (x6 != 3) {
            x1 = stack_40;
            0 = *(void*)(x1);
            __asm("fmov d1, #1.0");
            __asm("fadd d0, d1, d0");
            *(void*)(x1) = 0;
            x3 = *(void*)(x1 + 8);
            x2 += x3;
            *(void*)(x1 + 8) = x2;
        } else {
            x3 = stack_40;
            0 = *(void*)(x3);
            __asm("scvtf d1, x1");
            __asm("fadd d0, d0, d1");
            *(void*)(x3) = 0;
            x4 = *(void*)(x3 + 8);
            x1 = x2 * x1;
            *(void*)(x3 + 8) = x1;
        }
    } else {
        x1 = stack_60;
        x2 = stack_58;
        if (x1 <= x2) {
            goto label_32f084;
        } else {
            x3 = stack_40;
            0 = *(void*)(x3);
            __asm("scvtf d1, x1");
            __asm("scvtf d2, x2");
            __asm("fdiv d1, d1, d2");
            __asm("fadd d0, d1, d0");
            *(void*)(x3) = 0;
            x2 = *(void*)(x3 + 8);
            x1 += x2;
            *(void*)(x3 + 8) = x1;
        }
    }
    x0 += 0x7b8;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

