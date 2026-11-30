// sub_3633a0 at 0x3633a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3633a0()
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
    stack_30 = x30;
    stack_8 = x29;
    __asm("csel x1, x1, xzr, ge");
    sub_2fbf40(x0, x1, x2, 0x1000000000000);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

