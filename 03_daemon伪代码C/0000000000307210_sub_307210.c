// sub_307210 at 0x307210, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_307210()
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
    sub_3059a0(x0, x1, xzr, stack_0);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

