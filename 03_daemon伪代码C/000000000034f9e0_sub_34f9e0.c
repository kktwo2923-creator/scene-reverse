// sub_34f9e0 at 0x34f9e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34f9e0()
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
    x1 = *(void*)(x0);
    x1 = *(void*)(x1 + 8);
    x2 = -0x80000000;
    if (w1 == w2) {
        x0 = sub_34fa50();
        __asm("sbfiz x0, x0, #0x3, #0x20");
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 = x1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

