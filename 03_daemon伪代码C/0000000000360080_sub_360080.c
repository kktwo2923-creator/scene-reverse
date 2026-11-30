// sub_360080 at 0x360080, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_360080()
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
    stack_10 = x30;
    stack_8 = x29;
    *(uint64_t*)0x6e87a0 = wzr;
    x0 = sub_3684c0();
    x27 += 0x7a3;
    *(uint64_t*)0x6e87a3 = w0;
    x27 += 0x7a7;
    *(uint64_t*)0x6e87a7 = w1;
    x0 = *(uint64_t*)0x6a89e8;
    x0 += 11;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

