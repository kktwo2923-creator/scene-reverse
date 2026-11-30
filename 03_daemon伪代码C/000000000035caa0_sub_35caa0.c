// sub_35caa0 at 0x35caa0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35caa0()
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
    stack_40 = x1;
    if (x1 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x27 = *(void*)(x0);
        sub_358ff0(x0, sp + 0x40, 8);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

