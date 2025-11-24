package command;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.DeviceManager;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;


class CommandsTest {

    // Оголошення змінни на рівні класу, щоб її бачили всі тести
    private DeviceManager mockManager;

    // Цей метод запускається автоматично перед кожним тестом (@Test)
    @BeforeEach
    void setUp() {
        // Кожен тест отримуватиме чистий, свіжий мок
        mockManager = mock(DeviceManager.class);
    }

    @Test
    void testAddApplianceCommand() {
        AddApplianceCommand command = new AddApplianceCommand(mockManager);
        assertEquals("Додати новий прилад", command.getDescription());

        command.execute();

        verify(mockManager, times(1)).addAppliance();
    }

    @Test
    void testCalculateTotalPowerCommand() {
        CalculateTotalPowerCommand command = new CalculateTotalPowerCommand(mockManager);
        assertEquals("Розрахувати сумарну потужність", command.getDescription());

        command.execute();

        verify(mockManager, times(1)).calculateTotalPower();
    }

    @Test
    void testFindByPowerRangeCommand() {
        FindByPowerRangeCommand command = new FindByPowerRangeCommand(mockManager);
        assertEquals("Знайти потужності за діапазоном", command.getDescription());

        command.execute();

        verify(mockManager, times(1)).findByPowerRange();
    }

    @Test
    void testLoadDataCommand() {
        LoadDataCommand command = new LoadDataCommand(mockManager);
        assertEquals("Завантажити список приладів з файлу", command.getDescription());

        command.execute();

        verify(mockManager, times(1)).loadData();
    }

    @Test
    void testRemoveApplianceCommand() {
        RemoveApplianceCommand command = new RemoveApplianceCommand(mockManager);
        assertEquals("Видалити прилад", command.getDescription());

        command.execute();

        verify(mockManager, times(1)).removeAppliance();
    }

    @Test
    void testSaveDataCommand() {
        SaveDataCommand command = new SaveDataCommand(mockManager);
        assertEquals("Зберегти дані", command.getDescription());

        command.execute();

        verify(mockManager, times(1)).saveData();
    }

    @Test
    void testShowAllAppliancesCommand() {
        ShowAllAppliancesCommand command = new ShowAllAppliancesCommand(mockManager);
        assertEquals("Показати список приладів", command.getDescription());

        command.execute();

        verify(mockManager, times(1)).showAllAppliances();
    }

    @Test
    void testSortByPowerCommand() {
        SortByPowerCommand command = new SortByPowerCommand(mockManager);
        assertEquals("Сортувати за потужністю", command.getDescription());

        command.execute();

        verify(mockManager, times(1)).sortByPower();
    }

    @Test
    void testToggleApplianceStateCommand() {
        ToggleApplianceStateCommand command = new ToggleApplianceStateCommand(mockManager);
        assertEquals("Увімкнути або Вимкнути прилад", command.getDescription());

        command.execute();

        verify(mockManager, times(1)).toggleApplianceState();
    }

}