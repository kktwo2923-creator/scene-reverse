// sub_356360 at 0x356360, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_356360()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    x27 = *(void*)(x0);
    x0 += 8;
    sub_30b8d0(x0);
    x1 = stack_38;
    x0 = *(void*)(x1 + 16);
    if (x0 != 0) {
        sub_307210(x0, sp + 0x1f);
    }
    sub_30bda0(stack_20);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

