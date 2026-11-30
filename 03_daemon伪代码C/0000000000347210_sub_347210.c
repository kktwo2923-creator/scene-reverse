// sub_347210 at 0x347210, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_347210()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x0 += 0x800;
    sub_30b8d0();
    w1 = *(uint64_t*)0x6e7958;
    if (((w1 >> 0) & 1) == 0) {
        sub_334430("", 15);
    }
    x0 += 0x828;
    sub_302e70();
    x0 += 0x800;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

