// sub_348170 at 0x348170, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_348170()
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
    x0 += 0x60;
    x0 = sub_30e0a0();
    stack_20 = x0;
    sub_308180("", 7);
    x2 = stack_20;
    *(void*)(x2 + 8) = x1;
    w1 = *(uint64_t*)0x6e6aa0;
    if (w1 != 0) {
        x0 = sub_36bbd0(x0, x1, x2, *(void*)(x2));
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x3;
    }
    *(void*)(x2) = x0;
    x0 += 0xb60;
    sub_362510(x0, x2);
    sub_308180("", 11);
    w2 = *(uint64_t*)0x698384;
    *(uint64_t*)0x6e6628 = w2;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

