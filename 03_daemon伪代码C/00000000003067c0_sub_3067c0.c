// sub_3067c0 at 0x3067c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3067c0()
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
    x2 = *(void*)(x0 + 8);
    if (x2 == 0) {
        x1 = x0 + 0x50;
        x1 = *(void*)(x1);
        __asm("cset x1, ne");
        x0 = x1 ^ 1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = *(void*)(x0 + 0x20);
        if (x2 != 0) {
            stack_28 = x0;
            sub_355630(x2, x0);
            x0 = stack_28;
        }
        x1 = *(void*)(x0);
        __asm("cset x0, eq");
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

