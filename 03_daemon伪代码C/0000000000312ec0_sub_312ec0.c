// sub_312ec0 at 0x312ec0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_312ec0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    sub_330740(x2, x1, x2, x3, x4);
    sub_313460(stack_38, stack_40, stack_50, stack_58);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

