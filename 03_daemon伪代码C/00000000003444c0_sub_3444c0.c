// sub_3444c0 at 0x3444c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3444c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20 = w3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            w3 = stack_20;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    stack_58 = x2;
    sub_344550(x0, x1, x2, x3, 3);
    sub_36c7b0();
    x5 = stack_30;
    x27 = *(void*)(x5);
    x6 = stack_8;
    *(void*)(x5 + 0x35d8) = x6;
    x5 = *(uint64_t*)0x6be68c;
    x5 -= 1;
    *(uint64_t*)0x6be68c = w5;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

