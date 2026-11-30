// sub_325e00 at 0x325e00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_325e00()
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
    x3 = *(void*)(x26 + 8);
    x0 += 0xd60;
    x0 = sub_327130(x0, 4, 2, x3);
    x3 = stack_20;
    *(void*)(x3) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

