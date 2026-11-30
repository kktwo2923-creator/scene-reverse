// sub_3528f0 at 0x3528f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3528f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_352a18:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_352918:
    stack_68 = x1;
    stack_60 = x0;
    x5 = *(void*)(x1 + 0x60);
    x6 = x4 - x5;
    x6 = x4 & ((int64_t)x6 >> 63);
    w7 = *(void*)(x0);
    x8 = *(void*)(x0 + 4);
    x9 = 0x7cd0b7fd;
    w8 = w9 * w8;
    x7 ^= x8;
    x3 -= x4;
    stack_50 = x3;
    x3 = x5 - x4;
    x2 += x6;
    x0 = sub_351f50(x1, x7, x2, x3);
    stack_48 = x0;
    x2 = -1;
    stack_40 = w2;
    x0 = stack_58;
    x1 = stack_50;
    x2 = stack_70;
    x3 = xzr;
    while (true) {
        stack_58 = x0;
        stack_50 = x1;
        stack_70 = x2;
        stack_44 = w3;
        x2 = stack_60;
        w3 = *(void*)(x2);
        x2 = *(void*)(x2 + 4);
        x4 = 0x7cd0b7fd;
        w2 *= w4;
        x0 = sub_351f50(stack_68, x3 ^ x2);
        x2 = stack_48;
        __asm("cset x5, eq");
        sub_352bb0(stack_70, stack_50, stack_58, sp + 0x48, sp + 0x40);
        if (((w3 >> 0) & 1) != 0) {
            x4 = stack_40;
            x5 = stack_44;
            __asm("csel x3, x4, x5, lt");
            x4 = x0;
            x0 = x2;
            x2 = x4;
            continue;
        } else {
            break;
        }
        break;
    }
    x0 = stack_44;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_80 = x30;
    stack_8 = x29;
    x2 = *(void*)(x1 + 0x50)[0]; x3 = *(void*)(x1 + 0x50)[1];
    w4 = *(void*)(x0 + 16);
    if (x4 > x3 /* unsigned */) {
        sub_36bea0();
        goto label_352a18;
    }
    goto label_352918;
}

