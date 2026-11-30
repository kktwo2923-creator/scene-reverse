// sub_358f60 at 0x358f60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_358f60()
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
    x0 = sub_35be80(x2, x1);
    x1 = stack_30;
    x1 &= 1;
    x2 = x0 + 4;
    x3 = -1;
    stack_38[0] = x3; stack_38[1] = x2;
    x1 = 0x130;
    __asm("csel x1, x1, xzr, ne");
    x2 += 0xc20;
    x2 = 2;
    sub_35b2f0(x2 + x1, sp + 0x38, x2, x2);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

