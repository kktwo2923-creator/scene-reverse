// sub_316550 at 0x316550, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_316550()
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
    x0 = -0x80000000;
    x1 += 0xbb4;
    x0 = sub_321110(w0);
    x0 = sub_321270(w0);
    x0 += 0x960;
    sub_31fc40(x0, stack_24, x0);
    x0 = xzr;
    while (true) {
        if (x0 < 8) {
            x1 = -1;
            x2 += 0x778;
            *(void*)(x2 + x0) = w1;
            x0 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    x0 = 0x100000001;
    *(uint64_t*)0x6bcb20 = x0;
    x0 = 1;
    *(uint64_t*)0x6bca80 = w0;
    *(uint64_t*)0x6bca88 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

