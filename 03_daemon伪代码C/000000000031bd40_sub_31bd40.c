// sub_31bd40 at 0x31bd40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31bd40()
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
    x0 += 0xb48;
    sub_30b8d0();
    x1 = *(uint64_t*)0x6bbb50;
    x2 = *(uint64_t*)0x6bbb60;
    x27 += 0xb50;
    *(void*)(x27)[0] = xzr; *(void*)(x27)[1] = xzr;
    *(uint64_t*)0x6bbb60 = wzr;
    sub_33e830(sp + 0x18, x1, w2);
    x0 += 0xb48;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

