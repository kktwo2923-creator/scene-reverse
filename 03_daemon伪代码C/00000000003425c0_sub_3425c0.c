// sub_3425c0 at 0x3425c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3425c0()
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
    x0 = *(void*)(x26 + 8);
    sub_310920(x0);
    sub_34def0(stack_20);
    x0 += 0xd60;
    sub_30b890();
    x0 += 0x8d0;
    sub_316530(x0, stack_20);
    x0 += 0xd60;
    sub_30bd60();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

