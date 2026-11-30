// sub_30dd60 at 0x30dd60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30dd60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    x3 = *(uint64_t*)0x6e6114;
    if (w3 == 0) {
        w1 = *(uint64_t*)0x6e5c60;
        if (((w1 >> 0) & 1) != 0) {
            x1 = *(uint64_t*)0x6e5c68;
            x2 = *(void*)(x28 + 0x98);
            if (x2 == x1) {
                x1 = *(uint64_t*)0x6e5c70;
                x1 += 1;
                *(uint64_t*)0x6e5c70 = x1;
            }
        }
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x1 == 0) {
            x3 = 16;
        } else {
            if ((x0 & 7) != 0) {
                if ((x0 & 3) != 0) {
                    x3 = x0 & 1;
                    x3 = 2;
                    x4 = 1;
                    __asm("csel x3, x3, x4, eq");
                } else {
                    x3 = 4;
                }
            } else {
                x3 = 8;
            }
        }
        x2 += 0xba8;
        sub_30e2d0(x0, x3);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

