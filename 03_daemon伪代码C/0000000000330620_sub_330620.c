// sub_330620 at 0x330620, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_330620()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x0 = sub_30afd0();
    if (x0 == 0) {
        x3 = *(uint64_t*)0x698548;
        x4 = 0x200;
        __asm("csel x1, x4, x3, lo");
        x2 += 0xba0;
        sub_30e2d0(0x1200);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

