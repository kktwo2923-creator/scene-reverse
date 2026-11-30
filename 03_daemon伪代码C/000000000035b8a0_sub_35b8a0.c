// sub_35b8a0 at 0x35b8a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35b8a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x100;
        if (x17 <= x16 /* unsigned */) {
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
    x20 = sp - 0x180;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    stack_188 = x0;
    stack_190 = x1;
    x0 += 0x8a0;
    x0 = sub_366de0(x0, xzr, x2, x3);
    stack_118 = x0;
    x0 += 0xa20;
    x0 = sub_30e0a0();
    x3 = stack_198;
    x4 = stack_1a0;
    *(void*)(x0 + 8)[0] = x3; *(void*)(x0 + 8)[1] = x4;
    x4 = x0 + 0x38;
    w5 = *(uint64_t*)0x6e5aa0;
    if (w5 != 0) {
        sub_36bbd0();
        x1 = stack_190;
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x4;
    } else {
        x1 = stack_190;
    }
    stack_b0 = x0;
    *(void*)(x0) = x1;
    x1 = 2;
    *(void*)(x0 + 0x30) = x1;
    *(void*)(x0 + 0x20)[0] = x4; *(void*)(x0 + 0x20)[1] = xzr;
    x1 = xzr;
    x2 = stack_118;
    while (true) {
label_35b954:
        x0 = sub_351470(x0, x1, x2, x3);
        stack_77 = w11;
        stack_120 = x0;
        stack_128[0] = x1; stack_128[1] = x2;
        stack_138[0] = x3; stack_138[1] = x4;
        stack_148[0] = x5; stack_148[1] = x6;
        stack_158[0] = x7; stack_158[1] = x8;
        stack_168[0] = x9; stack_168[1] = x10;
        x1 = sp + 0xc0;
        x2 = sp + 0x120;
        0 = *(void*)(x2)[0]; 0 = *(void*)(x2)[1];
        *(void*)(x1)[0] = 0; *(void*)(x1)[1] = 0;
        0 = *(void*)(x2 + 0x20)[0]; 0 = *(void*)(x2 + 0x20)[1];
        *(void*)(x1 + 0x20)[0] = 0; *(void*)(x1 + 0x20)[1] = 0;
        0 = *(void*)(x2 + 0x40);
        *(void*)(x1 + 0x40) = 0;
        x25 = *(void*)(x2 + 0x50);
        *(void*)(x1 + 0x50) = x25;
        x1 = stack_78;
        x1 += 1;
        stack_a8 = x1;
        x1 = stack_c0[0]; x2 = stack_c0[1];
        x3 = stack_d0[0]; x4 = stack_d0[1];
        x5 = stack_e0[0]; x6 = stack_e0[1];
        x7 = stack_f0[0]; x8 = stack_f0[1];
        x9 = stack_100[0]; x10 = stack_100[1];
        x11 = stack_110;
        sub_35ba80(stack_188);
        x4 = stack_80;
        x5 = stack_a8;
        if (x4 < x5 /* unsigned */) {
            stack_a0 = x3;
            stack_98 = x2;
            stack_90 = x1;
            stack_88 = x0;
            x4 += 0x8a0;
            x0 = sub_366eb0(stack_b8, x5, x4, 1);
            x3 = stack_a0;
            x5 = x1;
            x6 = x0;
            x4 = x2;
            x0 = stack_88;
            x1 = stack_90;
            x2 = stack_98;
        } else {
            x6 = stack_b8;
        }
    }
    x0 = x6;
    x1 = x5;
    x2 = x4;
    return x0;
label_35b944:
    x0 = stack_b0;
    x3 = x4;
    x1 = x5;
    x2 = x6;
    goto label_35b954;
    x7 = x5 - 1;
    x7 = x6 + (x7 << 5);
    *(void*)(x7)[0] = x0; *(void*)(x7)[1] = x1;
    *(void*)(x7 + 16)[0] = x2; *(void*)(x7 + 16)[1] = x3;
    w0 = stack_77;
    if (((w0 >> 0) & 1) != 0) {
        goto label_35b944;
    }
    x0 = x6;
    x1 = x5;
    x2 = x4;
    return x0;
}

