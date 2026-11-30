// sub_35aa60 at 0x35aa60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35aa60()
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
    stack_68 = x2;
    sub_358bc0(x0, x1, 2, 1);
    x4 = stack_68;
    stack_40 = x4;
    x4 = 1;
    sub_358eb0(x0, x1, 0x25, sp + 0x40, x4, x4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

