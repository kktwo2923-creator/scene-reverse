// sub_36c600 at 0x36c600, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36c600(int64_t x0)
{
    x8 = 0xac;
    __asm("svc #0x0");
    __asm("sxtw x0, w0");
    x1 = stack_8;
    x8 = 0x81;
    __asm("svc #0x0");
    return x0;
}

