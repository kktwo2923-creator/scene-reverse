// sub_30a550 at 0x30a550, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30a550()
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
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    stack_40 = x1;
    x3 = *(void*)(x0);
    x0 = sub_362fc0(x3, x0, xzr);
    x3 = stack_38;
    sub_36c0b0(x0, stack_40, *(void*)(x3));
    x0 = stack_20;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

