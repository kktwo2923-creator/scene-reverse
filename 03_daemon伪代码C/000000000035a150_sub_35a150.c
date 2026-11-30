// sub_35a150 at 0x35a150, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35a150()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35a244:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_35a20c:
    x6 = *(void*)(x7 + (x6 << 3));
    x4 = 1;
    sub_358eb0(stack_70, stack_40, 0x27, sp + 0x50, x4, x4, x6);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_80 = x30;
    stack_8 = x29;
    x4 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x4 + 0xb8);
    stack_68 = x4;
    x4 = *(void*)(x4 + 0x30);
    x4 = *(void*)(x4 + 0xd0);
    x0 = sub_358bc0(x0, x1, 1, 1, x4);
    x4 = stack_68;
    x5 = x4 + 0x1a8;
    x6 = stack_48;
    x6 &= 1;
    stack_48 = x6;
    x7 = *(void*)(x5 + (x6 << 3));
    x7 += 1;
    *(void*)(x5 + (x6 << 3)) = x7;
    stack_58[0] = xzr; stack_58[1] = xzr;
    x4 = *(void*)(x4 + 0x98);
    stack_58[0] = x4; stack_58[1] = x7;
    x4 = 2;
    sub_358eb0(x0, x1, 16, sp + 0x58, x4, x4);
    x4 = stack_38;
    x27 = *(void*)(x4);
    x5 = *(void*)(x4 + 0x1240);
    if (x5 != 0) {
        stack_50 = xzr;
        x6 = *(void*)(x4 + 0x1240);
        x7 += 0x3b0;
        x8 = stack_48;
        x7 += (x8 << 5);
        if (x6 >= 4 /* unsigned */) {
            sub_36bea0();
            goto label_35a244;
        } else {
            goto label_35a20c;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

