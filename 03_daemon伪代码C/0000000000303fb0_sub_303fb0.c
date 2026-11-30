// sub_303fb0 at 0x303fb0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_303fb0()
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
    stack_30 = x30;
    stack_8 = x29;
    x1 = *(void*)(x26 + 8);
    x0 += 0xd60;
    sub_30b8d0(x0, x1);
    x0 += 0xc40;
    sub_3287a0(x0, stack_20);
    x0 += 0xd60;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

