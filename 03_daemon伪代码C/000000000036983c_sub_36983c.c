// sub_36983c at 0x36983c, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36983c(int64_t x0, int64_t x1)
{
    stack_8 = w0;
    stack_10 = x1;
    x28 += 0x460;
    x7 = sp;
    x0 = x7 - 0x10000;
    *(uint64_t*)0x6bb470 = x0;
    *(uint64_t*)0x6bb478 = x0;
    *(uint64_t*)0x6bb460 = x0;
    *(uint64_t*)0x6bb468 = x7;
    x12 = *(uint64_t*)0x6a59d8;
    if (x12 == 0) {
        sub_36ce40();
        x0 = *(void*)(x28);
        x0 += 0x3a0;
        *(void*)(x28 + 16) = x0;
        *(void*)(x28 + 0x18) = x0;
        x0 += 0xc60;
        *(uint64_t*)0x6bbc60 = x28;
        sub_36d400(x0);
        x0 = stack_8;
        stack_8 = w0;
        x0 = stack_10;
        sub_36d3d0(x0);
        sub_36d2c0();
        sub_36d360();
        x0 += 0x810;
    } else {
        __asm("mrs x0, tpidr_el0");
        x3 = x0;
        x2 += 0x560;
        x1 = &sub_369370;
        x0 = x28;
    }
}

