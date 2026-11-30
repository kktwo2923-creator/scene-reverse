// sub_35ca30 at 0x35ca30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35ca30()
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
    x1 = *(void*)(x26 + 0x20)[0]; x2 = *(void*)(x26 + 0x20)[1];
    x0 += 0xbc0;
    sub_30b8d0(x0, x1, x2);
    sub_358220(stack_20, stack_18);
    x0 += 0xbc0;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

