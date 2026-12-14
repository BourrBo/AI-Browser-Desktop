// ~_Init_atexit @ 140054c30

/* Library Function - Single Match
    public: __cdecl _Init_atexit::~_Init_atexit(void) __ptr64
   
   Library: Visual Studio 2019 Release */

void __thiscall _Init_atexit::~_Init_atexit(_Init_atexit *this)

{
  longlong lVar1;
  PVOID pvVar2;
  
  while (DAT_140071330 < 10) {
    lVar1 = DAT_140071330 * 8;
    DAT_140071330 = DAT_140071330 + 1;
    pvVar2 = DecodePointer(*(PVOID *)(&DAT_140073240 + lVar1));
    if (pvVar2 != (PVOID)0x0) {
      (*(code *)PTR__guard_dispatch_icall_1400553c0)();
    }
  }
  return;
}

