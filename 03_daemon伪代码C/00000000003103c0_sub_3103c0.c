// sub_3103c0 at 0x3103c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3103c0()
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
    stack_20 = x30;
    stack_8 = x29;
    x1 = *(void*)(x26 + 8);
    x0 += 0xd60;
    sub_30b8d0(x0, x1);
    x0 += 0x8d0;
    x0 = sub_316400();
    x1 = stack_10;
    *(void*)(x1) = x0;
    x27 = *(void*)(x0);
    w1 = *(uint64_t*)0x6d9ea0;
    x2 = x0 + 0x8f0;
    x0 += 0xd60;
    sub_30bda0(x0, w1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

