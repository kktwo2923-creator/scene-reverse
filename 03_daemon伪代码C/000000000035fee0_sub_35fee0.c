// sub_35fee0 at 0x35fee0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35fee0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
label_360074:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_360048:
    x0 += 0x7ab;
    if (x1 != x0) {
        sub_36c0b0();
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_90 = x30;
    stack_8 = x29;
    x3 = 1;
    *(uint64_t*)0x6e5f20 = w3;
    x27 += 0xa20;
    x1 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
    x4 = 0x6c;
    __asm("csel x2, x3, x4, lt");
    x0 += 0xf22;
    if (x1 != x0) {
        sub_36c0b0();
    }
    x0 = 1;
    stack_8 = w0;
    x0 = 0x80002;
    sub_36cd60(x0);
    x0 = stack_18;
    stack_84 = w0;
    if (((w0 >> 31) & 1) != 0) {
        x27 = "";
        x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
        x27 = "";
        x5 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
        x27 = "";
        x7 = *(void*)(x27)[0]; x8 = *(void*)(x27)[1];
        stack_58[0] = x3; stack_58[1] = x4;
        stack_68[0] = x5; stack_68[1] = x6;
        x27 = sp + 0x74;
        *(void*)(x27)[0] = x7; *(void*)(x27)[1] = x8;
        sub_368470(2, sp + 0x58, 0x2c);
        x3 = 2;
        sub_36c4a0(x0, x1, x2, w3);
        x0 = stack_84;
    }
    stack_8 = w0;
    x0 += 0xf20;
    stack_10 = x0;
    x0 = 0x6e;
    sub_36cd40(w0);
    x0 = stack_20;
    if (((w0 >> 31) & 1) != 0) {
        x27 = "runtime: cannot ";
        x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
        x27 = "connect to /d";
        x5 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
        x27 = "ev/socket/logdw";
        x7 = *(void*)(x27)[0]; x8 = *(void*)(x27)[1];
        x27 = sp + 0x2b;
        *(void*)(x27)[0] = x3; *(void*)(x27)[1] = x4;
        x27 = sp + 0x3b;
        *(void*)(x27)[0] = x5; *(void*)(x27)[1] = x6;
        stack_48[0] = x7; stack_48[1] = x8;
        sub_368470(2, sp + 0x2b, 0x2d);
        x3 = 2;
        sub_36c4a0(x0, x1, x2, w3);
    }
    x3 = stack_84;
    *(uint64_t*)0x6e68c8 = x3;
    x27 += 0x9e0;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    x3 = x2 + 11;
    if (x3 > 0x400 /* unsigned */) {
        sub_36bea0(0x400);
        goto label_360074;
    }
    goto label_360048;
}

