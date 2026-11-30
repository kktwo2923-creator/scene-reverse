// sub_364020 at 0x364020, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_364020()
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
    stack_50 = x1;
    x2 += 0x7c8;
    x1 = *(uint64_t*)0x6e67c8;
    x2 = 1;
    __asm("csel x0, x2, x0, le");
    x0 = sub_32e610(x0, x1);
    if (((w0 >> 0) & 1) != 0) {
        x4 = stack_50;
        sub_32e6c0(stack_28, stack_30, x4 + 1, 2);
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

