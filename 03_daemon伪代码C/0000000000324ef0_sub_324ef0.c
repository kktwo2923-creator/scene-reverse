// sub_324ef0 at 0x324ef0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_324ef0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    x0 = *(void*)(x26 + 8)[0]; x1 = *(void*)(x26 + 8)[1];
    x0 = sub_359680(x0, x1);
    if (((w0 >> 0) & 1) != 0) {
        x0 = sub_359690();
        x0 = sub_359780(x0, x1);
        if (((w0 >> 0) & 1) != 0) {
            sub_356530(stack_40, stack_38, stack_28);
            sub_359790(stack_40, stack_38);
        }
    }
    x0 = stack_30;
    x27 = *(void*)(x0);
    sub_30b890();
    sub_3282f0(stack_30, stack_28, xzr);
    sub_30bd60(stack_30);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

