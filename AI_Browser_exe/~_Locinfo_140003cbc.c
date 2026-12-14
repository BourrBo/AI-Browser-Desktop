// ~_Locinfo @ 140003cbc

/* Library Function - Single Match
    public: __cdecl std::_Locinfo::~_Locinfo(void) __ptr64
   
   Libraries: Visual Studio 2012 Release, Visual Studio 2019 Release */

void __thiscall std::_Locinfo::~_Locinfo(_Locinfo *this)

{
  _Locinfo_dtor(this);
  if (*(LPVOID *)(this + 0x58) != (LPVOID)0x0) {
    FUN_14002d0c8(*(LPVOID *)(this + 0x58));
  }
  *(undefined8 *)(this + 0x58) = 0;
  if (*(LPVOID *)(this + 0x48) != (LPVOID)0x0) {
    FUN_14002d0c8(*(LPVOID *)(this + 0x48));
  }
  *(undefined8 *)(this + 0x48) = 0;
  if (*(LPVOID *)(this + 0x38) != (LPVOID)0x0) {
    FUN_14002d0c8(*(LPVOID *)(this + 0x38));
  }
  *(undefined8 *)(this + 0x38) = 0;
  if (*(LPVOID *)(this + 0x28) != (LPVOID)0x0) {
    FUN_14002d0c8(*(LPVOID *)(this + 0x28));
  }
  *(undefined8 *)(this + 0x28) = 0;
  if (*(LPVOID *)(this + 0x18) != (LPVOID)0x0) {
    FUN_14002d0c8(*(LPVOID *)(this + 0x18));
  }
  *(undefined8 *)(this + 0x18) = 0;
  if (*(LPVOID *)(this + 8) != (LPVOID)0x0) {
    FUN_14002d0c8(*(LPVOID *)(this + 8));
  }
  *(undefined8 *)(this + 8) = 0;
  _Lockit::~_Lockit((_Lockit *)this);
  return;
}

