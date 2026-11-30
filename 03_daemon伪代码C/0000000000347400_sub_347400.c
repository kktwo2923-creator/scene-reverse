// sub_347400 at 0x347400, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_347400()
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
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    x0 += 0xc80;
    sub_30b8d0();
    sub_36c7b0();
    x1 = stack_8;
    x2 = stack_28;
    sub_36c7b0(x0, x1);
    x1 = stack_8;
    x2 = stack_28;
    x0 += 0xc80;
    sub_30bda0(x0, x1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

