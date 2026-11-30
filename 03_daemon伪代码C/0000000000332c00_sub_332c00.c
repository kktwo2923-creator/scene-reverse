// sub_332c00 at 0x332c00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_332c00()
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
    sub_36c620(x0, x1);
    x0 = stack_38;
    x0 = *(void*)(x0 + 0x40);
    x1 = stack_40;
    stack_10[0] = x0; stack_10[1] = x1;
    sub_36c630();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

