// sub_347150 at 0x347150, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_347150()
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
    stack_30 = x30;
    stack_8 = x29;
    x0 += 0x800;
    sub_30b8d0();
    w1 = *(uint64_t*)0x6e7958;
    if (((w1 >> 0) & 1) == 0) {
        sub_334430("", 15);
    }
    while (true) {
        x27 += 0x948;
        w1 = *(void*)(x27)[0]; w2 = *(void*)(x27)[1];
        if (w2 <= w1 /* unsigned */) {
            x0 += 0x828;
            sub_302dc0();
            continue;
        } else {
            break;
        }
        break;
    }
    x2 = x1 + 1;
    *(uint64_t*)0x6e7948 = w2;
    x1 &= 0x1f;
    x2 += 0x828;
    x1 = *(void*)(x2 + (x1 << 3));
    x0 += 0x800;
    sub_30bda0(x0, x1);
    x0 = stack_20;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

