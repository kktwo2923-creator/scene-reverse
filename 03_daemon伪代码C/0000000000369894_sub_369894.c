// sub_369894 at 0x369894, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_369894()
{
    (*x12)();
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
}

