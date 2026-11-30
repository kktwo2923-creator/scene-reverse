// sub_330f60 at 0x330f60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_330f60()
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
    x1 += 0x610;
    w1 = *(uint64_t*)0x6e5610;
    if (w1 == 0) {
        x0 += 0x7e8;
        sub_30b8d0();
        x1 += 0x610;
        w1 = *(uint64_t*)0x6e5610;
        if (w1 == 0) {
            sub_331b00();
            x0 = 1;
            x1 += 0x610;
            *(uint64_t*)0x6e5610 = w0;
        }
        x0 += 0x7e8;
        sub_30bda0();
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

